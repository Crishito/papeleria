package com.david.web.app.manejodesesiones.models;

import java.util.Objects;

public class ItemCarro {

    private int cantidad;
    private Producto producto;

    public ItemCarro(int cantidad, Producto producto) {
        this.cantidad = cantidad;
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    // --- CORRECCIÓN IMPORTANTE ---
    // Cambiado de getPrecio() a getPrecioVenta() para coincidir con tu modelo Producto
    public double getSubtotal() { // En la factura a veces lo llamamos getImporte, decide un solo nombre
        return cantidad * producto.getPrecioVenta();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemCarro itemCarro = (ItemCarro) o;
        // Comparamos por el ID único del producto
        // Nota: Asegúrate que producto.getIdProducto() devuelva un Integer o int
        return Objects.equals(this.producto.getIdProducto(), itemCarro.producto.getIdProducto());
    }

    // --- AGREGADO NECESARIO ---
    @Override
    public int hashCode() {
        return Objects.hash(producto.getIdProducto());
    }
}