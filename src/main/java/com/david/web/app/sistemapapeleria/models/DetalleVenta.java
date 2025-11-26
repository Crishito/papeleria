package com.david.web.app.sistemapapeleria.models;

public class DetalleVenta {
    private String nombreProducto; // Guardamos solo el nombre para el reporte
    private double precioUnitario;
    private int cantidad;
    private double importe;

    // Getters y Setters
    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public double getImporte() { return importe; }
    public void setImporte(double importe) { this.importe = importe; }
}

