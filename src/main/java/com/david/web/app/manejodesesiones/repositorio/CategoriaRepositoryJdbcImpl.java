package com.david.web.app.manejodesesiones.repositorio;

import com.david.web.app.manejodesesiones.models.Categoria;

import java.sql.SQLException;
import java.util.List;

public class CategoriaRepositoryJdbcImpl implements Repository<Categoria>{
    @Override
    public List<Categoria> listar() throws SQLException {
        return List.of();
    }

    @Override
    public Categoria porId(Long id) throws SQLException {
        return null;
    }

    @Override
    public void guardar(Categoria categoria) throws SQLException {

    }

    @Override
    public void eliminar(Long id) throws SQLException {

    }

    @Override
    public void desactivar(Long id) throws SQLException {

    }

    @Override
    public void activar(Long id) throws SQLException {

    }
}
