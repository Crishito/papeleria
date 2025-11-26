package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.repositorio.ProductoRepositoryJdbcImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/productos/eliminar")
public class EliminarProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection conn = (Connection) req.getAttribute("conn");
        ProductoRepositoryJdbcImpl repo = new ProductoRepositoryJdbcImpl(conn);
        long id = Long.parseLong(req.getParameter("id"));

        try {
            repo.eliminar(id);
            resp.sendRedirect(req.getContextPath() + "/productos");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
