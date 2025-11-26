package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.Categoria;
import com.david.web.app.sistemapapeleria.repositorio.CategoriaRepositoryJdbcImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/categorias/crear-rapido")
public class AgregarCategoriaServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection conn = (Connection) req.getAttribute("conn");
        CategoriaRepositoryJdbcImpl repo = new CategoriaRepositoryJdbcImpl(conn);

        String nombre = req.getParameter("catNombre");

        try {
            Categoria c = new Categoria();
            c.setNombre(nombre);
            c.setDescripcion("Creada desde formulario de producto");
            repo.guardar(c);

            // Redirigimos DE VUELTA al formulario de producto
            resp.sendRedirect(req.getContextPath() + "/form-producto");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}