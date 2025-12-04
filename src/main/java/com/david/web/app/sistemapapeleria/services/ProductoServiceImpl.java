package com.david.web.app.sistemapapeleria.services;

import com.david.web.app.sistemapapeleria.models.Producto;
import com.david.web.app.sistemapapeleria.repositorio.ProductoRepositoryJdbcImpl;
import com.david.web.app.sistemapapeleria.repositorio.Repository;
import com.david.web.app.sistemapapeleria.util.Conexion;// Usamos tu clase Conexion
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImpl implements ProductoService {
    private Repository<Producto> repository;

    public ProductoServiceImpl(Connection connection) {
        this.repository = new ProductoRepositoryJdbcImpl(connection);
    }


    @Override
    public List<Producto> listar() {

        // Abre la conexión al entrar y la CIERRA AUTOMÁTICAMENTE al salir del bloque.
        try (Connection conn = Conexion.getConnection()) {
            // Instanciamos el DAO pasándole la conexión activa
            Repository<Producto> repository = new ProductoRepositoryJdbcImpl(conn);
            // Ejecutamos la consulta
            return repository.listar();
        } catch (SQLException e) {
            // Si hay error, lanzamos una excepción de tiempo de ejecución para que el Servlet se entere
            throw new ServiceJdbcException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public Optional<Producto> porId(Long id) {
        try (Connection conn = Conexion.getConnection()) {

            Repository<Producto> repository = new ProductoRepositoryJdbcImpl(conn);
            return Optional.ofNullable(repository.porId(id));

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar el producto por ID: " + id, e);
        }
    }
    @Override
    public List<Producto> buscar(String nombre) {
        try {
            return ((ProductoRepositoryJdbcImpl) repository).buscarPorNombre(nombre);

        } catch (SQLException e) {
            throw new ServiceJdbcException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public List<Producto> listarBajoStock() {
        try {
            return ((ProductoRepositoryJdbcImpl) repository).listarBajoStock();
        } catch (SQLException e) {
            throw new ServiceJdbcException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public void activar(Long id) {
        try{
            repository.activar(id);
        } catch (SQLException e) {
            throw new ServiceJdbcException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public void desactivar(Long id) {
        try{
            repository.desactivar(id);
        } catch (SQLException e) {
            throw new ServiceJdbcException(e.getMessage(), e.getCause());
        }
    }
}