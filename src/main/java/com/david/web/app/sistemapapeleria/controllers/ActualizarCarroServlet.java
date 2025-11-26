package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.DetalleCarro;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/actualizar-carro")
public class ActualizarCarroServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        DetalleCarro carro = (DetalleCarro) session.getAttribute("carro");

        if (carro != null) {
            try {
                Long id = Long.parseLong(req.getParameter("id"));
                String accion = req.getParameter("accion");

                if ("sumar".equals(accion)) {
                    carro.updateCantidad(id, 1); // Suma 1
                } else if ("restar".equals(accion)) {
                    carro.updateCantidad(id, -1); // Resta 1
                } else if ("eliminar".equals(accion)) {
                    carro.eliminarItem(id); // Borra todo
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        // Volvemos al carrito para ver los cambios
        resp.sendRedirect(req.getContextPath() + "/carro.jsp");
    }
}
