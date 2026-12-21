package modelos;

import java.math.BigDecimal;

public class Vehiculo {

    private final int id;
    private final String marca;
    private final String modelo;
    private final int anio;
    private final BigDecimal precio;
    private final int kilometraje;
    private final String estado;

    public Vehiculo(int id, String marca, String modelo, int anio,
                    BigDecimal precio, int kilometraje, String estado) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        this.kilometraje = kilometraje;
        this.estado = estado;
    }

    public int getId() { return id; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAnio() { return anio; }
    public BigDecimal getPrecio() { return precio; }
    public int getKilometraje() { return kilometraje; }
    public String getEstado() { return estado; }
}
