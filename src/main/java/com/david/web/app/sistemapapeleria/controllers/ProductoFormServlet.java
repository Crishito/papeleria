package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.Categoria;
import com.david.web.app.sistemapapeleria.models.Producto;
import com.david.web.app.sistemapapeleria.repositorio.CategoriaRepositoryJdbcImpl;
import com.david.web.app.sistemapapeleria.repositorio.ProductoRepositoryJdbcImpl;
import com.david.web.app.sistemapapeleria.services.ProductoService;
import com.david.web.app.sistemapapeleria.services.ProductoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@WebServlet("/productos-form")
public class ProductoFormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection conn = (Connection) req.getAttribute("conn");
        ProductoService service = new ProductoServiceImpl(conn);

        // 1. Cargar Categorías
        CategoriaRepositoryJdbcImpl categoriaRepo = new CategoriaRepositoryJdbcImpl(conn);
        List<Categoria> categorias = null;
        try {
            categorias = categoriaRepo.listar();
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        // 2. LEER EL ID
        long id = 0L;
        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            id = 0L;
        }

        // 3. Preparar el Producto
        Producto producto = new Producto();
        if (id > 0) {
            Optional<Producto> o = service.porId(id);
            if (o.isPresent()) {
                producto = o.get();
            }
        }

        // 4. Enviar al jsp
        req.setAttribute("categorias", categorias);
        req.setAttribute("producto", producto);

        getServletContext().getRequestDispatcher("/form_producto.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection conn = (Connection) req.getAttribute("conn");
        ProductoRepositoryJdbcImpl repo = new ProductoRepositoryJdbcImpl(conn);
        String nombre = req.getParameter("nombre");
        String sku = req.getParameter("sku");
        String descripcion = req.getParameter("descripcion");
        String imagen = req.getParameter("imagen");
        long id = 0;
        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            id = 0; // Si falla, es creación
        }

        double precio = 0.0;
        try {
            precio = Double.parseDouble(req.getParameter("precio"));
        } catch (NumberFormatException | NullPointerException e) {
            precio = 0.0;
        }

        int stock = 0;
        try {
            stock = Integer.parseInt(req.getParameter("stock"));
        } catch (NumberFormatException | NullPointerException e) {
            stock = 0;
        }

        int idCategoria = 0;
        try {
            idCategoria = Integer.parseInt(req.getParameter("categoria"));
        } catch (NumberFormatException | NullPointerException e) {
            idCategoria = 0;
        }

        // LLENAR EL OBJETO
        Producto p = new Producto();
        p.setIdProducto((int)id); // Aquí asignamos el ID recuperado (si es >0 será UPDATE) - recordar
        p.setNombre(nombre);
        p.setPrecioVenta(precio);
        p.setStock(stock);
        p.setCodigoSKU(sku);
        p.setDescripcion(descripcion);
        p.setImagenUrl(imagen);
        p.setCondicion(1);

        Categoria c = new Categoria();
        c.setIdCategoria(idCategoria);
        p.setCategoria(c);
        // GUARDAR
        try {
            repo.guardar(p);
            resp.sendRedirect(req.getContextPath() + "/productos");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500, e.getMessage());
        }
    }
}