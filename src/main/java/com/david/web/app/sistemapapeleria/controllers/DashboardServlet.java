package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.repositorio.ProductoRepositoryJdbcImpl;
import com.david.web.app.sistemapapeleria.repositorio.VentaRepositoryJdbcImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/admin/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Seguridad: Solo Admin puede entrar
        HttpSession session = req.getSession();
        String rol = (String) session.getAttribute("rol");

        if (rol == null || !"admin".equals(rol)) {
            resp.sendRedirect(req.getContextPath() + "/login.html"); // ¡Fuera intrusos!
            return;
        }

        // 2. Obtener Datos
        Connection conn = (Connection) req.getAttribute("conn");
        VentaRepositoryJdbcImpl ventaRepo = new VentaRepositoryJdbcImpl(conn);
        ProductoRepositoryJdbcImpl prodRepo = new ProductoRepositoryJdbcImpl(conn);

        try {
            int ventasHoy = ventaRepo.contarVentasDia();
            double dineroHoy = ventaRepo.sumarIngresosDia();
            int bajoStock = prodRepo.contarBajoStock();

            // 3. Enviar al JSP
            req.setAttribute("ventasHoy", ventasHoy);
            req.setAttribute("dineroHoy", dineroHoy);
            req.setAttribute("bajoStock", bajoStock);

            getServletContext().getRequestDispatcher("/dashboard.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500, "Error cargando dashboard: " + e.getMessage());
        }
    }
}