package com.david.web.app.manejodesesiones.controllers;

import com.david.web.app.manejodesesiones.models.DetalleCarro;
import com.david.web.app.manejodesesiones.models.ItemCarro;
import com.david.web.app.manejodesesiones.services.LoginService;
import com.david.web.app.manejodesesiones.services.LoginServiceImpl;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell; // Importante para alinear celdas
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/factura-pdf")
public class FacturaPdfServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Validación de Sesión y Carrito
        LoginService auth = new LoginServiceImpl();
        Optional<String> usernameOptional = auth.getUsername(req);
        HttpSession session = req.getSession();
        DetalleCarro carro = (DetalleCarro) session.getAttribute("carro");

        if (usernameOptional.isEmpty() || carro == null || carro.getItems().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "No se puede generar factura: carrito vacío o sin sesión.");
            return;
        }

        // 2. Configuración de Cabeceras HTTP
        resp.setContentType("application/pdf");
        resp.setHeader("Content-disposition", "attachment; filename=factura_compra.pdf");

        // 3. Generación del PDF
        try (Document document = new Document()) {
            PdfWriter.getInstance(document, resp.getOutputStream());
            document.open();

            // --- TÍTULO Y DATOS CLIENTE ---
            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);

            document.add(new Paragraph("Factura de Compra", fontTitulo));
            document.add(new Paragraph("Cliente: " + usernameOptional.get()));
            document.add(new Paragraph("Fecha: " + java.time.LocalDate.now())); // Agregué la fecha actual
            document.add(new Paragraph(" ")); // Espacio en blanco

            // --- TABLA DE PRODUCTOS ---
            PdfPTable tablaItems = new PdfPTable(4);
            tablaItems.setWidthPercentage(100);
            // Ajustamos anchos relativos de columnas (Nombre más ancho)
            tablaItems.setWidths(new float[] { 3.5f, 1f, 1f, 1f });

            // Cabeceras
            tablaItems.addCell(new Phrase("Producto", fontBold));
            tablaItems.addCell(new Phrase("Precio U.", fontBold));
            tablaItems.addCell(new Phrase("Cant.", fontBold));
            tablaItems.addCell(new Phrase("Total", fontBold));

            // Cuerpo de la tabla
            for (ItemCarro item : carro.getItems()) {
                tablaItems.addCell(item.getProducto().getNombre());

                // CORRECCIÓN: Usamos getPrecioVenta()
                tablaItems.addCell("$" + String.format("%.2f", item.getProducto().getPrecioVenta()));

                // Centramos la cantidad
                PdfPCell celdaCantidad = new PdfPCell(new Phrase(String.valueOf(item.getCantidad())));
                celdaCantidad.setHorizontalAlignment(Element.ALIGN_CENTER);
                tablaItems.addCell(celdaCantidad);

                tablaItems.addCell("$" + String.format("%.2f", item.getSubtotal())); // Asumo que en ItemCarro tu metodo de total es getImporte() o getSubtotal()
            }

            document.add(tablaItems);

            // --- TABLA DE TOTALES ---
            document.add(new Paragraph(" ")); // Espacio

            PdfPTable tablaTotales = new PdfPTable(2);
            tablaTotales.setWidthPercentage(40); // Más pequeña
            tablaTotales.setHorizontalAlignment(Element.ALIGN_RIGHT); // Alineada a la derecha

            // Subtotal
            tablaTotales.addCell("Subtotal:");
            tablaTotales.addCell("$" + String.format("%.2f", carro.getSubtotal())); // Asegúrate que DetalleCarro tenga getSubtotal()

            // IVA (Asumiendo cálculo en Java o en el objeto carro)
            // Si tu objeto 'carro' no tiene getIva(), calcúlalo aquí: carro.getTotal() * 0.15
            tablaTotales.addCell("IVA (15%):");
            // Ajusta esta línea según cómo tengas tu clase DetalleCarro
            // Si no tienes getIva(), usa: carro.getTotal() - carro.getSubtotal()
            tablaTotales.addCell("$" + String.format("%.2f", carro.getTotal() * 0.15));

            // Total Final
            PdfPCell celdaTotalLabel = new PdfPCell(new Phrase("TOTAL:", fontBold));
            celdaTotalLabel.setBorderWidthTop(2f); // Borde más grueso arriba
            tablaTotales.addCell(celdaTotalLabel);

            PdfPCell celdaTotalValue = new PdfPCell(new Phrase("$" + String.format("%.2f", carro.getTotal()), fontBold));
            celdaTotalValue.setBorderWidthTop(2f);
            tablaTotales.addCell(celdaTotalValue);

            document.add(tablaTotales);

        } catch (DocumentException e) {
            throw new IOException(e.getMessage());
        }
    }
}