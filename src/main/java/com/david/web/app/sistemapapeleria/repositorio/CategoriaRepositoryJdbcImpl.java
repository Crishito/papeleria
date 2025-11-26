package com.david.web.app.sistemapapeleria.repositorio;

import com.david.web.app.sistemapapeleria.models.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepositoryJdbcImpl implements Repository<Categoria> {
    private Connection conn;

    public CategoriaRepositoryJdbcImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<Categoria> listar() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        // Ordenamos por nombre para que salga bonito en el Select
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM CATEGORIA ORDER BY Nombre ASC")) {
            while (rs.next()) {
                Categoria c = new Categoria();
                c.setIdCategoria(rs.getInt("ID_Categoria"));
                c.setNombre(rs.getString("Nombre"));
                categorias.add(c);
            }
        }
        return categorias;
    }

    @Override
    public void guardar(Categoria categoria) throws SQLException {
        String sql = "INSERT INTO CATEGORIA (Nombre, Descripcion) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, categoria.getNombre());
            stmt.setString(2, categoria.getDescripcion());
            stmt.executeUpdate();
        }
    }

    //RECORDATORIO - ME FALTA LO DE DESACTIVAR Y ACTIVAR
    @Override public Categoria porId(Long id) throws SQLException { return null; }
    @Override public void eliminar(Long id) throws SQLException { }
    @Override public void desactivar(Long id) throws SQLException { }
    @Override public void activar(Long id) throws SQLException { }
}
