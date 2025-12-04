package com.david.web.app.sistemapapeleria.services;

import com.david.web.app.sistemapapeleria.models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> porId(Long id);
    List<Producto> buscar(String nombre);
    List<Producto> listarBajoStock();
    void activar(Long id);
    void desactivar(Long id);
}

