package com.david.web.app.sistemapapeleria.repositorio;

import com.david.web.app.sistemapapeleria.models.Usuario;
import java.sql.*;
import java.util.List;


//  metodo 'porUsername'
public class UsuarioRepositoryJdbcImpl implements Repository<Usuario> {

    private Connection conn;

    public UsuarioRepositoryJdbcImpl(Connection conn) {
        this.conn = conn;
    }

    //  METODO LOGIN SERVLET
    public Usuario porUsername(String username) throws SQLException {
        Usuario usuario = null;
        String sql = "SELECT * FROM USUARIO WHERE Username = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setIdUsuario(rs.getLong("ID_Usuario"));
                    usuario.setUsername(rs.getString("Username"));
                    usuario.setPassword(rs.getString("Password"));
                    usuario.setNombre(rs.getString("Nombre"));
                    usuario.setApellido(rs.getString("Apellido"));
                    usuario.setRol(rs.getString("Rol"));
                }
            }
        }
        return usuario;
    }

    // Métodos de la interfaz
    @Override public List<Usuario> listar() throws SQLException { return null; }
    @Override public Usuario porId(Long id) throws SQLException { return null; }


    @Override
    public void guardar(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO USUARIO (Username, Password, Nombre, Apellido, Rol) VALUES (?,?,?,?,'cliente')";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getUsername());
            stmt.setString(2, usuario.getPassword());
            stmt.setString(3, usuario.getNombre());
            stmt.setString(4, usuario.getApellido());

            stmt.executeUpdate();
        }
    }
    @Override public void eliminar(Long id) throws SQLException { }
    @Override public void desactivar(Long id) throws SQLException { }
    @Override public void activar(Long id) throws SQLException { }
}