package com.david.web.app.manejodesesiones.controllers;

import com.david.web.app.manejodesesiones.models.Producto;
import com.david.web.app.manejodesesiones.services.LoginService;
import com.david.web.app.manejodesesiones.services.LoginServiceImpl;
import com.david.web.app.manejodesesiones.services.ProductoService;
import com.david.web.app.manejodesesiones.services.ProductoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        //1.- conexion que el filtro puse en el req
        Connection conn = (Connection) req.getAttribute ("conn");
        // Esto garantiza que la tabla se llene aunque seas un invitado.
        ProductoService service = new ProductoServiceImpl(conn);
        List<Producto> productos = service.listar();

        // Enviamos la lista al JSP
        req.setAttribute("productos", productos);


        // PASO 2: VERIFICAR SESIÓN (PARA CONTROLAR BOTONES)

        LoginService auth = new LoginServiceImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        // Enviamos banderas al JSP para que él decida qué botones pintar
        if (usernameOptional.isPresent()) {
            req.setAttribute("isLoggedIn", true);
            req.setAttribute("username", usernameOptional.get());
        } else {
            req.setAttribute("isLoggedIn", false);
        }

        // PASO 3: MOSTRAR LA VISTA
        getServletContext().getRequestDispatcher("/listar.jsp").forward(req, resp);
    }
}