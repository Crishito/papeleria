package com.david.web.app.manejodesesiones.controllers;

import com.david.web.app.manejodesesiones.models.DetalleCarro;
import com.david.web.app.manejodesesiones.models.ItemCarro;
import com.david.web.app.manejodesesiones.models.Producto;
import com.david.web.app.manejodesesiones.services.ProductoService;
import com.david.web.app.manejodesesiones.services.ProductoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Long.parseLong(req.getParameter("id"));

        ProductoService service = new ProductoServiceImpl();
        Optional<Producto> producto = service.porId(id);
        if (producto.isPresent()) {
            ItemCarro item = new ItemCarro(1,producto.get());
            HttpSession session = req.getSession();
            DetalleCarro detalleCarro;
            if(session.getAttribute("carro") == null){
                detalleCarro = new DetalleCarro();
                session.setAttribute("carro", detalleCarro);
            }else {
                detalleCarro = (DetalleCarro) session.getAttribute("carro");
            }
            detalleCarro.addItem(item);
            session.setAttribute("mensajeConfirmacion", "¡Has agregado '" + producto.get().getNombre() + "' al carro!");
        }

        resp.sendRedirect(req.getContextPath() + "/producto.html");
    }
}
