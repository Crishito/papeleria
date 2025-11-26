package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.Venta;
import com.david.web.app.sistemapapeleria.repositorio.VentaRepositoryJdbcImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet("/admin/ventas-hoy")
public class VentaDiaServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection conn = (Connection) req.getAttribute("conn");
        VentaRepositoryJdbcImpl repo = new VentaRepositoryJdbcImpl(conn);

        try {
            List<Venta> ventas = repo.listarVentasHoy();
            req.setAttribute("ventas", ventas);
            getServletContext().getRequestDispatcher("/ventas_hoy.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
