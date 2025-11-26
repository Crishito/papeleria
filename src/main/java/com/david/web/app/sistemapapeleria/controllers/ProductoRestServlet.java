package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.Producto;
import com.david.web.app.sistemapapeleria.services.ProductoService;
import com.david.web.app.sistemapapeleria.services.ProductoServiceImpl;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;

// La URL empieza por /api para distinguirla de las páginas normales
@WebServlet("/api/productos")
public class ProductoRestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Configurar la respuesta para que sea JSON
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        // 2. Obtener conexión del Filtro (Igual que siempre)
        Connection conn = (Connection) req.getAttribute("conn");

        try {
            // 3. Obtener la lista de productos
            ProductoService service = new ProductoServiceImpl(conn);
            List<Producto> productos = service.listar();

            // 4. Convertir la lista Java a texto JSON usando GSON
            Gson gson = new Gson();
            String jsonRespuesta = gson.toJson(productos);

            // 5. Enviar la respuesta
            PrintWriter out = resp.getWriter();
            out.print(jsonRespuesta);
            out.flush();

        } catch (Exception e) {
            // En REST, los errores también se suelen enviar como JSON
            resp.setStatus(500);
            resp.getWriter().print("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
}