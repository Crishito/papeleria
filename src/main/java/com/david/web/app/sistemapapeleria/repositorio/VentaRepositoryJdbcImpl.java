package com.david.web.app.sistemapapeleria.repositorio;

import com.david.web.app.sistemapapeleria.models.DetalleCarro;
import com.david.web.app.sistemapapeleria.models.ItemCarro;
import com.david.web.app.sistemapapeleria.models.Usuario;
import java.sql.*;
import java.util.ArrayList;
import com.david.web.app.sistemapapeleria.models.Venta;
import com.david.web.app.sistemapapeleria.models.DetalleVenta;
import com.david.web.app.sistemapapeleria.models.Producto;
import java.util.List;

public class VentaRepositoryJdbcImpl {
    private Connection conn;

    public VentaRepositoryJdbcImpl(Connection conn) {
        this.conn = conn;
    }

    public int guardarVenta(DetalleCarro carro, Usuario usuario) throws SQLException {
        int idVenta = 0;

        // Guardar Cabecera (VENTAS)
        String sqlVenta = "INSERT INTO VENTAS (Total, ID_Usuario, Fecha) VALUES (?, ?, NOW())";
        try (PreparedStatement stmt = conn.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setDouble(1, carro.getTotal());
            stmt.setLong(2, usuario.getIdUsuario()); // Asegúrate de tener getIdUsuario()
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    idVenta = rs.getInt(1);
                }
            }
        }

        // Guardar Detalles (DETALLE_VENTAS)
        String sqlDetalle = "INSERT INTO DETALLE_VENTAS (ID_Venta, ID_Producto, Cantidad, Precio_Unitario, Importe) VALUES (?,?,?,?,?)";
        try (PreparedStatement stmt = conn.prepareStatement(sqlDetalle)) {
            for (ItemCarro item : carro.getItems()) {
                stmt.setInt(1, idVenta);
                stmt.setInt(2, item.getProducto().getIdProducto());
                stmt.setInt(3, item.getCantidad());
                stmt.setDouble(4, item.getProducto().getPrecioVenta());
                stmt.setDouble(5, item.getSubtotal());
                stmt.addBatch();
            }
            stmt.executeBatch();
        }

        return idVenta;
    }

    // Contar ventas del día
    public int contarVentasDia() throws SQLException {
        String sql = "SELECT COUNT(*) FROM VENTAS WHERE DATE(Fecha) = CURDATE()";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    // Sumar dinero del día
    public double sumarIngresosDia() throws SQLException {
        String sql = "SELECT SUM(Total) FROM VENTAS WHERE DATE(Fecha) = CURDATE()";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            double total = rs.next() ? rs.getDouble(1) : 0.0;
            return total;
        }
    }

    // Recuperar Venta por ID (Cabecera)
    public Venta porId(int id) throws SQLException {
        Venta venta = null;
        String sql = "SELECT * FROM VENTAS WHERE ID_Venta = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    venta = new Venta();
                    venta.setIdVenta(rs.getInt("ID_Venta"));
                    venta.setTotal(rs.getDouble("Total"));
                    venta.setFecha(rs.getTimestamp("Fecha").toLocalDateTime());
                }
            }
        }
        return venta;
    }

    public List<DetalleVenta> obtenerDetalles(int idVenta) throws SQLException {
        List<DetalleVenta> detalles = new ArrayList<>();
        String sql = "SELECT d.*, p.Nombre, p.Precio_Venta FROM DETALLE_VENTAS d " +
                "INNER JOIN PRODUCTO p ON d.ID_Producto = p.ID_Producto " +
                "WHERE d.ID_Venta = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idVenta);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    DetalleVenta dv = new DetalleVenta();
                    dv.setCantidad(rs.getInt("Cantidad"));
                    dv.setPrecioUnitario(rs.getDouble("Precio_Unitario"));
                    dv.setImporte(rs.getDouble("Importe"));

                    Producto p = new Producto();
                    p.setNombre(rs.getString("Nombre"));
                    p.setPrecioVenta(rs.getDouble("Precio_Venta"));
                    dv.setNombreProducto(rs.getString("Nombre"));
                    detalles.add(dv);
                }
            }
        }
        return detalles;
    }
    //metodo para listar la ventas del dia
    public List<Venta> listarVentasHoy() throws SQLException {
        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT v.*, u.Username FROM VENTAS v " +
                "INNER JOIN USUARIO u ON v.ID_Usuario = u.ID_Usuario " +
                "WHERE DATE(v.Fecha) = CURDATE() ORDER BY v.Fecha DESC";

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Venta v = new Venta();
                v.setIdVenta(rs.getInt("ID_Venta"));
                v.setTotal(rs.getDouble("Total"));
                v.setFecha(rs.getTimestamp("Fecha").toLocalDateTime());
                v.setNombreUsuario(rs.getString("Username"));
                ventas.add(v);
            }
        }
        return ventas;
    }

    // Listar historial de compras de un usuario
    public List<Venta> listarPorUsuario(int idUsuario) throws SQLException {
        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT * FROM VENTAS WHERE ID_Usuario = ? ORDER BY Fecha DESC";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Venta v = new Venta();
                    v.setIdVenta(rs.getInt("ID_Venta"));
                    v.setTotal(rs.getDouble("Total"));
                    // Convertimos Timestamp a LocalDateTime
                    v.setFecha(rs.getTimestamp("Fecha").toLocalDateTime());
                    ventas.add(v);
                }
            }
        }
        return ventas;
    }
}