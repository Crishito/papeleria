package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.DetalleVenta;
import com.david.web.app.sistemapapeleria.models.Venta;
import com.david.web.app.sistemapapeleria.repositorio.VentaRepositoryJdbcImpl;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet("/factura-pdf")
public class FacturaPdfServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Obtener conexión del Filtro
        Connection conn = (Connection) req.getAttribute("conn");

        try {
            // 2. Obtener ID de la URL (?id=5)
            String idStr = req.getParameter("id");
            if (idStr == null) {
                resp.sendRedirect(req.getContextPath() + "/productos"); // Si no hay ID, volver al inicio
                return;
            }
            int idVenta = Integer.parseInt(idStr);

            // 3. Buscar datos en la BD
            VentaRepositoryJdbcImpl repo = new VentaRepositoryJdbcImpl(conn);
            Venta venta = repo.porId(idVenta);
            List<DetalleVenta> detalles = repo.obtenerDetalles(idVenta);

            if (venta == null) {
                resp.sendError(404, "La venta no existe.");
                return;
            }

            // 4. CONFIGURACIÓN DEL PDF
            resp.setContentType("application/pdf");
            resp.setHeader("Content-disposition", "attachment; filename=factura_venta_" + idVenta + ".pdf");

            // 5. Generar Documento
            try (Document document = new Document()) {
                PdfWriter.getInstance(document, resp.getOutputStream());
                document.open();

                // Títulos
                Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
                document.add(new Paragraph("Papelería 'El Estudiante'", fontTitulo));
                document.add(new Paragraph("Factura de Venta #: " + idVenta));
                document.add(new Paragraph("Fecha: " + venta.getFecha().toString()));
                document.add(new Paragraph(" "));

                // Tabla de Productos
                PdfPTable tabla = new PdfPTable(4); // Producto, Precio, Cant, Importe
                tabla.setWidthPercentage(100);
                tabla.addCell("Producto");
                tabla.addCell("Precio U.");
                tabla.addCell("Cant.");
                tabla.addCell("Total");

                for (DetalleVenta item : detalles) {
                    tabla.addCell(item.getNombreProducto());
                    tabla.addCell("$" + item.getPrecioUnitario());
                    tabla.addCell(String.valueOf(item.getCantidad()));
                    tabla.addCell("$" + item.getImporte());
                }
                document.add(tabla);

                // Totales
                document.add(new Paragraph(" "));
                Paragraph pTotal = new Paragraph("TOTAL A PAGAR: $" + venta.getTotal(), fontTitulo);
                pTotal.setAlignment(Element.ALIGN_RIGHT);
                document.add(pTotal);

            } catch (DocumentException e) {
                throw new IOException("Error al crear PDF", e);
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500, "Error interno: " + e.getMessage());
        }
    }
}