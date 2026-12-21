package DAO;

import conexiones.Conexion;
import excepciones.VehiculoInvalidoException;
import modelos.Vehiculo;

import java.math.BigDecimal;
import java.sql.*;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    public List<Vehiculo> listar() throws SQLException {
        String sql = "SELECT id, marca, modelo, anio, precio, "
                + "kilometraje, estado FROM vehiculos ORDER BY id";

        List<Vehiculo> lista = new ArrayList<>();

        try (Connection cn = Conexion.obtener();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Vehiculo(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio"),
                        rs.getBigDecimal("precio"),
                        rs.getInt("kilometraje"),
                        rs.getString("estado")
                ));
            }
        }
        return lista;
    }

    public int insertar(Vehiculo v)
            throws SQLException, VehiculoInvalidoException {
        validar(v);
        String sql = "INSERT INTO vehiculos "
                + "(marca, modelo, anio, precio, kilometraje, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection cn = Conexion.obtener();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            asignarCampos(ps, v);
            return ps.executeUpdate();
        }
    }

    public int actualizar(Vehiculo v)
            throws SQLException, VehiculoInvalidoException {
        validar(v);
        String sql = "UPDATE vehiculos SET marca=?, modelo=?, anio=?, "
                + "precio=?, kilometraje=?, estado=? WHERE id=?";
        try (Connection cn = Conexion.obtener();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            asignarCampos(ps, v);
            ps.setInt(7, v.getId());
            return ps.executeUpdate();
        }
    }

    public int eliminar(int id) throws SQLException {
        String sql = "DELETE FROM vehiculos WHERE id=?";
        try (Connection cn = Conexion.obtener();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private void asignarCampos(PreparedStatement ps, Vehiculo v)
            throws SQLException {
        ps.setString(1, v.getMarca());
        ps.setString(2, v.getModelo());
        ps.setInt(3, v.getAnio());
        ps.setBigDecimal(4, v.getPrecio());
        ps.setInt(5, v.getKilometraje());
        ps.setString(6, v.getEstado());
    }

    private void validar(Vehiculo v) throws VehiculoInvalidoException {
        if (v.getMarca().isBlank() || v.getModelo().isBlank()) {
            throw new VehiculoInvalidoException("Marca y modelo requeridos.");
        }
        if (v.getMarca().length() > 50 || v.getModelo().length() > 80) {
            throw new VehiculoInvalidoException("Marca o modelo muy largo.");
        }
        if (v.getAnio() < 1900 || v.getAnio() > Year.now().getValue() + 1) {
            throw new VehiculoInvalidoException("Año fuera de rango.");
        }
        if (v.getPrecio() == null
                || v.getPrecio().compareTo(new BigDecimal("0.01")) < 0
                || v.getPrecio().compareTo(new BigDecimal("99999999.99")) > 0
                || v.getPrecio().stripTrailingZeros().scale() > 2) {
            throw new VehiculoInvalidoException("Precio inválido (2 decimales).");
        }
        if (v.getKilometraje() < 0) {
            throw new VehiculoInvalidoException("Kilometraje negativo.");
        }
        if (v.getEstado() == null || !List.of("Disponible", "Reservado",
                "Vendido").contains(v.getEstado())) {
            throw new VehiculoInvalidoException("Seleccione un estado.");
        }
    }
}
