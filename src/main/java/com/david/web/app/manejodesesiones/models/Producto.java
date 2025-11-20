package com.david.web.app.manejodesesiones.models;

public class Producto {

    private int idProducto;
    private String nombre;
    private int stock;
    private Categoria categoria;
    private String descripcion;
    private Double precioVenta;
    private int condicion;

    // 2. Constructor Vacío
    public Producto() {
    }

    // 3. Constructor para CREAR (sin ID)
    public Producto(String nombre, int stock, Categoria categoria, String descripcion, Double precioVenta) {
        this.nombre = nombre;
        this.stock = stock;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
    }

    // 4. Constructor COMPLETO (con ID, para cuando lees de la BD)
    public Producto(int idProducto, String nombre, int stock, Categoria categoria, String descripcion, Double precioVenta,  int condicion) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.stock = stock;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
        this.condicion = condicion;
    }

    // 5. Getters y Setters (Actualizados)

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(Double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public int getCondicion() {
        return condicion;
    }

    public void setCondicion(int condicion) {
        this.condicion = condicion;
    }
}