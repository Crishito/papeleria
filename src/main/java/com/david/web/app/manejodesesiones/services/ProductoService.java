package com.david.web.app.manejodesesiones.services;

import com.david.web.app.manejodesesiones.models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> porId(Long id);
}

