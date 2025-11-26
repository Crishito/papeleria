package com.david.web.app.sistemapapeleria.services;

import com.david.web.app.sistemapapeleria.models.DetalleCarro;
import com.david.web.app.sistemapapeleria.models.ItemCarro;
import com.david.web.app.sistemapapeleria.models.Usuario;
import com.david.web.app.sistemapapeleria.repositorio.ProductoRepositoryJdbcImpl;
import com.david.web.app.sistemapapeleria.repositorio.VentaRepositoryJdbcImpl;

import java.sql.Connection;
import java.sql.SQLException;

public class VentaServiceImpl implements VentaService {

    private VentaRepositoryJdbcImpl ventaRepo;
    private ProductoRepositoryJdbcImpl productoRepo;

    // CONSTRUCTOR conexión del Filtro
    public VentaServiceImpl(Connection conn) {
        this.ventaRepo = new VentaRepositoryJdbcImpl(conn);
        this.productoRepo = new ProductoRepositoryJdbcImpl(conn);
    }

    @Override
    public int registrarCompra(DetalleCarro carro, Usuario usuario) {
        try {
            int idVenta = ventaRepo.guardarVenta(carro, usuario);
            for (ItemCarro item : carro.getItems()) {
                productoRepo.actualizarStock(item.getProducto().getIdProducto(), item.getCantidad());
            }

            return idVenta;

        } catch (SQLException e) {
            // Si algo falla, lanzo la excepción para que el Filtro haga ROLLBACK
            throw new ServiceJdbcException(e.getMessage(), e.getCause());
        }
    }
}