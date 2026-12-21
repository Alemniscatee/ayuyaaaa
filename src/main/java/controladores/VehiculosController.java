package controladores;

import DAO.VehiculoDAO;
import excepciones.VehiculoInvalidoException;
import exercises.last.HelloApplication;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import modelos.Vehiculo;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

public class VehiculosController {
    @FXML private Label lblUsuario, lblMensaje;
    @FXML private TableView<Vehiculo> tabla;
    @FXML private TableColumn<Vehiculo, Integer> colId, colAnio, colKm;
    @FXML private TableColumn<Vehiculo, String> colMarca, colModelo, colEstado;
    @FXML private TableColumn<Vehiculo, BigDecimal> colPrecio;
    @FXML private TextField txtMarca, txtModelo, txtAnio, txtPrecio, txtKm;
    @FXML private ComboBox<String> cmbEstado;

    private final VehiculoDAO dao = new VehiculoDAO();

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colAnio.setCellValueFactory(new PropertyValueFactory<>("anio"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colKm.setCellValueFactory(new PropertyValueFactory<>("kilometraje"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        cmbEstado.getItems().setAll("Disponible", "Reservado", "Vendido");
        cmbEstado.setValue("Disponible");

        tabla.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, actual) -> {
                    if (actual != null) llenarFormulario(actual);
                });

        recargar();
    }

    public void setUsuario(String usuario) {
        lblUsuario.setText("Sesión: " + usuario);
    }

    @FXML
    private void recargar() {
        refrescar("");
    }

    private void refrescar(String mensaje) {
        try {
            tabla.getItems().setAll(dao.listar());
            limpiar();
            lblMensaje.setText(mensaje + " Registros: "
                    + tabla.getItems().size());
        } catch (SQLException e) {
            error(mensaje + " No se pudo recargar la tabla.", e);
        }
    }

    private void llenarFormulario(Vehiculo v) {
        txtMarca.setText(v.getMarca());
        txtModelo.setText(v.getModelo());
        txtAnio.setText(String.valueOf(v.getAnio()));
        txtPrecio.setText(v.getPrecio().toPlainString());
        txtKm.setText(String.valueOf(v.getKilometraje()));
        cmbEstado.setValue(v.getEstado());
    }

    private Vehiculo leerFormulario(int id) {
        return new Vehiculo(
                id,
                txtMarca.getText().trim(),
                txtModelo.getText().trim(),
                Integer.parseInt(txtAnio.getText().trim()),
                new BigDecimal(txtPrecio.getText().trim()),
                Integer.parseInt(txtKm.getText().trim()),
                cmbEstado.getValue()
        );
    }

    @FXML
    private void insertar() {
        try {
            int filas = dao.insertar(leerFormulario(0));
            refrescar("Insertadas: " + filas + ".");
        } catch (NumberFormatException e) {
            error("Año, precio y kilometraje deben ser números.", null);
        } catch (VehiculoInvalidoException e) {
            error(e.getMessage(), null);
        } catch (SQLException e) {
            error("No se pudo insertar.", e);
        }
    }

    @FXML
    private void actualizar() {
        Vehiculo v = tabla.getSelectionModel().getSelectedItem();
        if (v == null) {
            error("Seleccione un vehículo para modificar.", null);
            return;
        }
        try {
            int filas = dao.actualizar(leerFormulario(v.getId()));
            refrescar("Actualizadas: " + filas + ".");
        } catch (NumberFormatException e) {
            error("Año, precio y kilometraje deben ser números.", null);
        } catch (VehiculoInvalidoException e) {
            error(e.getMessage(), null);
        } catch (SQLException e) {
            error("No se pudo actualizar.", e);
        }
    }

    @FXML
    private void eliminar() {
        Vehiculo v = tabla.getSelectionModel().getSelectedItem();
        if (v == null) {
            error("Seleccione un vehículo para eliminar.", null);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar " + v.getMarca() + " " + v.getModelo() + "?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {
            return;
        }

        try {
            int filas = dao.eliminar(v.getId());
            refrescar("Eliminadas: " + filas + ".");
        } catch (SQLException e) {
            error("No se pudo eliminar.", e);
        }
    }

    @FXML
    private void limpiar() {
        tabla.getSelectionModel().clearSelection();
        txtMarca.clear();
        txtModelo.clear();
        txtAnio.clear();
        txtPrecio.clear();
        txtKm.clear();
        cmbEstado.setValue("Disponible");
    }

    @FXML
    private void salir() {
        try {
            HelloApplication.mostrarLogin();
        } catch (IOException e) {
            error("No se pudo volver al login.", e);
        }
    }

    private void error(String mensaje, Exception e) {
        lblMensaje.setText(mensaje);
        if (e != null) e.printStackTrace();
    }
}
