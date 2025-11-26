package com.david.web.app.sistemapapeleria.repositorio; // Ajusta el paquete si es necesario

import com.david.web.app.sistemapapeleria.models.Categoria;
import com.david.web.app.sistemapapeleria.models.Producto;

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
        String sql = "SELECT p.*, c.Nombre as nombre_categoria, c.Condicion " +
                "FROM PRODUCTO as p " +
                "INNER JOIN CATEGORIA as c ON p.ID_Categoria = c.ID_Categoria";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                productos.add(getProducto(rs));
            }
        }
        return productos;
    }

    // MeTODO PARA EL BUSCADOR
    public List<Producto> buscarPorNombre(String busqueda) throws SQLException {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT p.*, c.Nombre as nombre_categoria, c.Condicion " +
                "FROM PRODUCTO as p " +
                "INNER JOIN CATEGORIA as c ON p.ID_Categoria = c.ID_Categoria " +
                "WHERE p.Nombre LIKE ? OR c.Nombre LIKE ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            // Seteamos el mismo texto de búsqueda para los dos signos de interrogación
            stmt.setString(1, "%" + busqueda + "%"); // Para p.Nombre
            stmt.setString(2, "%" + busqueda + "%"); // Para c.Nombre

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    productos.add(getProducto(rs));
                }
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
        if (producto.getIdProducto() > 0) {
            sql = "UPDATE PRODUCTO SET CodigoSKU=?, Nombre=?, Stock=?, ID_Categoria=?, Descripcion=?, Precio_Venta=?, Condicion=?, ImagenUrl=? WHERE ID_Producto=?";
        } else {
            sql = "INSERT INTO PRODUCTO (CodigoSKU, Nombre, Stock, ID_Categoria, Descripcion, Precio_Venta, Condicion, ImagenUrl) VALUES (?,?,?,?,?,?,?,?)";
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, producto.getCodigoSKU());
            stmt.setString(2, producto.getNombre());
            stmt.setInt(3, producto.getStock());
            stmt.setInt(4, producto.getCategoria().getIdCategoria());
            stmt.setString(5, producto.getDescripcion());
            stmt.setDouble(6, producto.getPrecioVenta());
            stmt.setInt(7, producto.getCondicion());
            stmt.setString(8, producto.getImagenUrl());
            if (producto.getIdProducto() > 0) {
                stmt.setInt(9, producto.getIdProducto());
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

    //  MeTODO  PARA MAPEAR
    private Producto getProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("ID_Producto"));
        p.setNombre(rs.getString("Nombre"));
        p.setDescripcion(rs.getString("Descripcion"));
        p.setPrecioVenta(rs.getDouble("Precio_Venta"));
        p.setStock(rs.getInt("Stock"));
        p.setCondicion(rs.getInt("Condicion"));
        p.setCodigoSKU(rs.getString("CodigoSKU"));
        p.setImagenUrl(rs.getString("ImagenUrl"));
        Categoria c = new Categoria();
        c.setIdCategoria(rs.getInt("ID_Categoria"));
        c.setNombre(rs.getString("nombre_categoria"));
        c.setCondicion(rs.getInt("Condicion"));

        p.setCategoria(c);
        return p;
    }

    public void actualizarStock(int idProducto, int cantidadVendida) throws SQLException {
        String sql = "UPDATE PRODUCTO SET Stock = Stock - ? WHERE ID_Producto = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cantidadVendida);
            stmt.setInt(2, idProducto);
            stmt.executeUpdate();
        }
    }
    public int contarBajoStock() throws SQLException {
        String sql = "SELECT COUNT(*) FROM PRODUCTO WHERE Stock < 5";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    public List<Producto> listarBajoStock() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        // Buscamos productos con stock menor a 5 - para el stock critico
        String sql = "SELECT p.*, c.Nombre as nombre_categoria, c.Condicion " +
                "FROM PRODUCTO as p " +
                "INNER JOIN CATEGORIA as c ON p.ID_Categoria = c.ID_Categoria " +
                "WHERE p.Stock < 5";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                productos.add(getProducto(rs));
            }
        }
        return productos;
    }
}