package com.david.web.app.manejodesesiones.repositorio;

import com.david.web.app.manejodesesiones.models.Categoria;
import com.david.web.app.manejodesesiones.models.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositoryJdbcImpl implements Repository<Producto> {

    private Connection conn;

    public ProductoRepositoryJdbcImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        // IMPORTANTE: Usamos alias 'nombre_categoria' para no confundirlo con el nombre del producto
        String sql = "SELECT p.*, c.Nombre as nombre_categoria, c.Condicion " +
                "FROM PRODUCTO as p " +
                "INNER JOIN CATEGORIA as c ON p.ID_Categoria = c.ID_Categoria";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Producto p = getProducto(rs);
                productos.add(p);
            }
        }
        return productos;
    }

    @Override
    public Producto porId(Long id) throws SQLException {
        Producto producto = null;
        String sql = "SELECT p.*, c.Nombre as nombre_categoria, c.Condicion " +
                "FROM PRODUCTO as p " +
                "INNER JOIN CATEGORIA as c ON p.ID_Categoria = c.ID_Categoria " +
                "WHERE p.ID_Producto = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    producto = getProducto(rs);
                }
            }
        }
        return producto;
    }

    @Override
    public void guardar(Producto producto) throws SQLException {
        String sql;
        // Si el ID es 0 (y > 0), significa que es un producto nuevo -> INSERT
        // Si el ID es mayor a 0, es un producto existente -> UPDATE
        if (producto.getIdProducto() > 0) {
            sql = "UPDATE PRODUCTO SET Nombre=?, Stock=?, ID_Categoria=?, Descripcion=?, Precio_Venta=? WHERE ID_Producto=?";
        } else {
            sql = "INSERT INTO PRODUCTO (Nombre, Stock, ID_Categoria, Descripcion, Precio_Venta) VALUES (?,?,?,?,?)";
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, producto.getNombre());
            stmt.setInt(2, producto.getStock());
            // Aquí obtenemos solo el ID de la categoría para guardarlo en la FK
            stmt.setInt(3, producto.getCategoria().getIdCategoria());
            stmt.setString(4, producto.getDescripcion());
            stmt.setDouble(5, producto.getPrecioVenta());

            if (producto.getIdProducto() > 0) {
                stmt.setInt(6, producto.getCondicion());
                stmt.setInt(7, producto.getIdProducto());
            }

            stmt.executeUpdate();
        }
    }

    @Override
    public void eliminar(Long id) throws SQLException {
        String sql = "DELETE FROM PRODUCTO WHERE ID_Producto = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    // Metodo privado para mapear (convertir) el ResultSet a Objeto y no repetir código
    private Producto getProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("ID_Producto"));
        p.setNombre(rs.getString("Nombre"));
        p.setDescripcion(rs.getString("Descripcion"));
        p.setPrecioVenta(rs.getDouble("Precio_Venta"));
        p.setStock(rs.getInt("Stock"));
        p.setCondicion(rs.getInt("Condicion"));

        Categoria c = new Categoria();
        c.setIdCategoria(rs.getInt("ID_Categoria"));
        c.setNombre(rs.getString("nombre_categoria"));
        c.setCondicion(rs.getInt("condicion"));

        p.setCategoria(c);
        return p;
    }

    @Override
    public void desactivar(Long id) throws SQLException {
        String sql = "UPDATE PRODUCTO SET Condicion = 0 WHERE ID_Producto = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public void activar(Long id) throws SQLException {
        String sql = "UPDATE PRODUCTO SET Condicion = 1 WHERE ID_Producto = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }
}