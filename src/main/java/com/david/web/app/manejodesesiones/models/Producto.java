package com.david.web.app.manejodesesiones.models;
import java.io.IOException;
/*
 * creamos la clase producto (JB)
 * */

public class Producto {
    //declaramos las variables de mi objeto producto
    private Long idProducto;
    private String nombre;
    private String categoria;
    private Double precio;
    /*
     * creamos el constructor vacio - que nos permite ejecutar nuestra clase producto
     * */
    public Producto() {

    }
    /*
     * sobre carga de constructors
     * constructor que inicialice todos los parametros.
     * */
    public Producto(Long idProducto, String nombre, String categoria, Double precio) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;

    }
    /*
     * meotods getter and setter
     */
    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }
    public Long getIdProducto() {
        return idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}
