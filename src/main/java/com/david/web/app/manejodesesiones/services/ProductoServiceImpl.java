package com.david.web.app.manejodesesiones.services;

import com.david.web.app.manejodesesiones.models.Producto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProductoServiceImpl implements com.david.web.app.manejodesesiones.services.ProductoService {
    //sobre escribo el metodo listar de mi clase productoservice
    @Override
    public List<Producto> listar() {
        return Arrays.asList(new Producto(1L, "laptop", "computacion", 250.25)
                , new Producto(2L, "macbook", "computacion", 250.25)
                , new Producto(3L, "cama", "dormitorio", 350.01));
    }
}
