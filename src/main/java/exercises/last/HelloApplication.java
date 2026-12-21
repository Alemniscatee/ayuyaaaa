package exercises.last;

import controladores.VehiculosController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static Stage ventana;

    @Override
    public void start(Stage stage) throws IOException {
        ventana = stage;
        mostrarLogin();
    }

    public static void mostrarLogin() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource("login-view.fxml"));
        Scene escena = new Scene(loader.load(), 440, 330);
        ventana.setScene(escena);
        ventana.setTitle("AutoESFOT | Acceso");
        ventana.show();
    }

    public static void abrirInventario(String usuario) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource("vehiculos-view.fxml"));
        Scene escena = new Scene(loader.load(), 900, 650);
        VehiculosController controller = loader.getController();
        controller.setUsuario(usuario);
        ventana.setScene(escena);
        ventana.setTitle("AutoESFOT | Inventario");
        ventana.show();
    }
}
