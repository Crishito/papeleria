package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.Usuario;
import com.david.web.app.sistemapapeleria.models.Venta;
import com.david.web.app.sistemapapeleria.repositorio.UsuarioRepositoryJdbcImpl;
import com.david.web.app.sistemapapeleria.repositorio.VentaRepositoryJdbcImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet("/mis-pedidos")
public class HistorialServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Verificar sesión
        HttpSession session = req.getSession();
        String username = (String) session.getAttribute("username");

        if (username == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        Connection conn = (Connection) req.getAttribute("conn");

        try {
            // 2. Obtener el ID del usuario logueado
            UsuarioRepositoryJdbcImpl userRepo = new UsuarioRepositoryJdbcImpl(conn);
            Usuario usuario = userRepo.porUsername(username);

            // 3. Buscar sus ventas
            VentaRepositoryJdbcImpl ventaRepo = new VentaRepositoryJdbcImpl(conn);
            // Asegúrate de que getIdUsuario devuelve Long o int y haz el cast si es necesario
            List<Venta> historial = ventaRepo.listarPorUsuario(usuario.getIdUsuario().intValue());

            // 4. Enviar al JSP
            req.setAttribute("historial", historial);
            getServletContext().getRequestDispatcher("/mis_pedidos.jsp").forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}