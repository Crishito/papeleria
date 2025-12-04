package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.services.ProductoService;
import com.david.web.app.sistemapapeleria.services.ProductoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;

@WebServlet("/productos/cambiar-estado")
public class CambiarEstadoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection conn = (Connection) req.getAttribute("conn");
        ProductoService service = new ProductoServiceImpl(conn);

        long id;
        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            id = 0L;
        }
        String accion = req.getParameter("accion"); // activar o desactivar - espero

        if (id > 0 && accion != null) {
            try {
                if ("activar".equals(accion)) {
                    service.activar(id);
                    req.getSession().setAttribute("mensajeFlash", "Producto activado y visible en el catálogo.");
                } else if ("desactivar".equals(accion)) {
                    service.desactivar(id);
                    req.getSession().setAttribute("mensajeFlash", "Producto desactivado (oculto).");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        resp.sendRedirect(req.getContextPath() + "/productos");
    }
}