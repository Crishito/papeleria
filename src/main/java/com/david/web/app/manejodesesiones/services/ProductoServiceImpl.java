package com.david.web.app.manejodesesiones.services;

import com.david.web.app.manejodesesiones.models.Producto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImpl implements com.david.web.app.manejodesesiones.services.ProductoService {
    //sobre escribo el metodo listar de mi clase productoservice
    @Override
    public List<Producto> listar() {
        return Arrays.asList(new Producto(1L, "laptop", "computacion", 250.25)
                , new Producto(2L, "macbook", "computacion", 250.25)
                , new Producto(3L, "cama", "dormitorio", 350.01));
    }

    @Override
    public Optional<Producto> porId(Long id){
        return listar().stream().filter(p->p.getIdProducto().equals(id)).findAny();

    }

}
