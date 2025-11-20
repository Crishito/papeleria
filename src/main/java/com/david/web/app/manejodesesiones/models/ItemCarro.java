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



    public double getSubtotal() {
        return cantidad * producto.getPrecioVenta();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemCarro itemCarro = (ItemCarro) o;
        // Comparamos por el ID único del producto

        return Objects.equals(this.producto.getIdProducto(), itemCarro.producto.getIdProducto());
    }


    @Override
    public int hashCode() {
        return Objects.hash(producto.getIdProducto());
    }
}