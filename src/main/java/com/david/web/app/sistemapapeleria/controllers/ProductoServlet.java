package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.Producto;
import com.david.web.app.sistemapapeleria.services.LoginService;
import com.david.web.app.sistemapapeleria.services.LoginServiceImpl;
import com.david.web.app.sistemapapeleria.services.ProductoService;
import com.david.web.app.sistemapapeleria.services.ProductoServiceImpl;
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

        //4 conexion que el filtro puse en el req
        Connection conn = (Connection) req.getAttribute ("conn");
        ProductoService service = new ProductoServiceImpl(conn);
        List<Producto> productos;
        String busqueda = req.getParameter("q");
        String filtro =  req.getParameter("filtro");
        if (busqueda != null && !busqueda.trim().isEmpty()) {
            productos = service.buscar(busqueda);
        }else if("bajo_stock".equals(filtro)){
            productos=service.listarBajoStock();
        }else {
            productos = service.listar();
        }
        req.setAttribute("productos", productos);


        // VERIFICAR SESIÓN

        LoginService auth = new LoginServiceImpl();
        Optional<String> usernameOptional = auth.getUsername(req);
        if (usernameOptional.isPresent()) {
            req.setAttribute("isLoggedIn", true);
            req.setAttribute("username", usernameOptional.get());
        } else {
            req.setAttribute("isLoggedIn", false);
        }

        // VISTA
        getServletContext().getRequestDispatcher("/listar.jsp").forward(req, resp);
    }
}