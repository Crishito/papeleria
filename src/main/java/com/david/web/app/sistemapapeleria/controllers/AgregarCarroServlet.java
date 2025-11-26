package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.DetalleCarro;
import com.david.web.app.sistemapapeleria.models.ItemCarro;
import com.david.web.app.sistemapapeleria.models.Producto;
import com.david.web.app.sistemapapeleria.services.ProductoService;
import com.david.web.app.sistemapapeleria.services.ProductoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.util.Optional;

@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Long id = Long.parseLong(req.getParameter("id"));

            // 1. Obtener conexión del Filtro
            Connection conn = (Connection) req.getAttribute("conn");
            ProductoService service = new ProductoServiceImpl(conn);
            Optional<Producto> producto = service.porId(id);

            if (producto.isPresent()) {
                ItemCarro item = new ItemCarro(1, producto.get());
                HttpSession session = req.getSession();
                DetalleCarro detalleCarro;

                // 2. Obtener o crear carrito
                if (session.getAttribute("carro") == null) {
                    detalleCarro = new DetalleCarro();
                    session.setAttribute("carro", detalleCarro);
                } else {
                    detalleCarro = (DetalleCarro) session.getAttribute("carro");
                }

                // 3. Agregar item
                detalleCarro.addItem(item);

                // 4. GUARDAR MENSAJE
                session.setAttribute("mensajeFlash", "¡" + producto.get().getNombre() + " se agregó al carrito!");
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        // 5. Redirigir
        resp.sendRedirect(req.getContextPath() + "/productos");
    }
}