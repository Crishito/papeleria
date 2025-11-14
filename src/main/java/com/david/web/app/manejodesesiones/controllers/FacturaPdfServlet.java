package com.david.web.app.manejodesesiones.controllers;
import com.david.web.app.manejodesesiones.models.ItemCarro;
import com.david.web.app.manejodesesiones.models.DetalleCarro;
import com.david.web.app.manejodesesiones.services.LoginService;
import com.david.web.app.manejodesesiones.services.LoginServiceImpl;
import com.lowagie.text.*;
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
public class FacturaPdfServlet  extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LoginService auth = new LoginServiceImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        HttpSession session = req.getSession();
        DetalleCarro carro = (DetalleCarro) session.getAttribute("carro");

        if(usernameOptional.isEmpty()||carro==null||carro.getItems().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,"NO se puede generar factura, no tiene una sesion o el carro esta vacio");
            return;
        }
        resp.setContentType("application/pdf");
        resp.setHeader("Content-disposition", "attachment; filename=factura_compra.pdf");

        // 4. Crear el Documento
        // Usamos resp.getOutputStream() para escribir el PDF directo a la respuesta
        try (Document document = new Document()) {
            PdfWriter.getInstance(document, resp.getOutputStream());
            document.open();

            // 5. Añadir Título y Cliente
            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);

            document.add(new Paragraph("Factura de Compra", fontTitulo));
            document.add(new Paragraph("Cliente: " + usernameOptional.get()));
            document.add(new Paragraph(" ")); // Un espacio

            // 6. Añadir Tabla de Productos
            PdfPTable tablaItems = new PdfPTable(4); // 4 Columnas
            tablaItems.setWidthPercentage(100);

            // Cabeceras de la tabla
            tablaItems.addCell("Producto");
            tablaItems.addCell("Precio Unit.");
            tablaItems.addCell("Cantidad");
            tablaItems.addCell("Subtotal Item");

            // Llenar con los items del carro
            for (ItemCarro item : carro.getItems()) {
                tablaItems.addCell(item.getProducto().getNombre());
                tablaItems.addCell("$" + String.format("%.2f", item.getProducto().getPrecio()));
                tablaItems.addCell(String.valueOf(item.getCantidad()));
                tablaItems.addCell("$" + String.format("%.2f", item.getSubtotal()));
            }

            document.add(tablaItems); // Añadimos la tabla de items al documento

            // 7. Añadir Tabla de Totales (Subtotal, IVA, Total)
            PdfPTable tablaTotales = new PdfPTable(2);
            tablaTotales.setWidthPercentage(50);
            tablaTotales.setHorizontalAlignment(Element.ALIGN_RIGHT);
            tablaTotales.addCell("Subtotal:");
            tablaTotales.addCell("$" + String.format("%.2f", carro.getSubtotal()));
            tablaTotales.addCell("IVA (15%):");
            tablaTotales.addCell("$" + String.format("%.2f", carro.getIva()));
            tablaTotales.addCell(new Phrase("Total:", fontBold));
            tablaTotales.addCell(new Phrase("$" + String.format("%.2f", carro.getTotal()), fontBold));

            document.add(new Paragraph(" ")); // Un espacio
            document.add(tablaTotales); // Añadimos la tabla de totales

        } catch (DocumentException e) {
            // Manejo de error si el PDF falla
            throw new IOException(e.getMessage());
        }
    }
}
