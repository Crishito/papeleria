package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.DetalleCarro;
import com.david.web.app.sistemapapeleria.models.Usuario;
import com.david.web.app.sistemapapeleria.repositorio.UsuarioRepositoryJdbcImpl;
import com.david.web.app.sistemapapeleria.services.VentaServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;

@WebServlet("/procesar-compra")
public class ProcesarCompraServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        DetalleCarro carro = (DetalleCarro) session.getAttribute("carro");
        String username = (String) session.getAttribute("username");

        if (carro == null || carro.getItems().isEmpty() || username == null) {
            resp.sendRedirect(req.getContextPath() + "/carro.jsp");
            return;
        }

        Connection conn = (Connection) req.getAttribute("conn");

        try {
            //  Usuario completO para la BD
            UsuarioRepositoryJdbcImpl userRepo = new UsuarioRepositoryJdbcImpl(conn);
            Usuario usuario = userRepo.porUsername(username);
            // Proceso la venta
            VentaServiceImpl ventaService = new VentaServiceImpl(conn);
            int idVenta = ventaService.registrarCompra(carro, usuario);
            session.removeAttribute("carro");

            resp.sendRedirect(req.getContextPath() + "/compra_exito.jsp?id=" + idVenta);

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500, "Error al procesar la compra: " + e.getMessage());
        }
    }
}