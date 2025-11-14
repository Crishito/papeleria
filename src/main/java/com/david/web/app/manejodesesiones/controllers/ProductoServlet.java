package com.david.web.app.manejodesesiones.controllers;

import com.david.web.app.manejodesesiones.services.LoginService;
import com.david.web.app.manejodesesiones.services.LoginServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.david.web.app.manejodesesiones.models.Producto;
import com.david.web.app.manejodesesiones.services.ProductoService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.http.HttpSession;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

@WebServlet({"/producto.html", "/producto.xls"})
public class ProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //implemento un nuevo objeto de tipo, productoserviceimplement
        ProductoService service = new com.david.web.app.manejodesesiones.services.ProductoServiceImpl();
        List<Producto> productos = service.listar();

        LoginService auth = new LoginServiceImpl();
        Optional<String> usernameOptional = auth.getUsername(req);
        final boolean isLoggedIn = usernameOptional.isPresent();
        HttpSession session = req.getSession();
        // 2. Buscamos el mensaje
        String mensajeFlash = (String) session.getAttribute("mensajeConfirmacion");

        // 3. Si existe, lo borramos de la sesión para que solo se muestre una vez
        if (mensajeFlash != null) {
            session.removeAttribute("mensajeConfirmacion");
        }


        String servletPath = req.getServletPath();
        boolean esXls = servletPath.endsWith(".xls");
        if (esXls) {

            // Si NO está logueado, no le damos el excel y lo mandamos al login
            if (!isLoggedIn) {
                resp.sendRedirect(req.getContextPath() + "/login.html");
                return; // Salimos del metodo
            }

            //configuro el archivo excel como respuesta (tu código original)
            resp.setContentType("application/vnd.ms-excel");
            resp.setHeader("Content-disposition", "attachment; filename=productos.xls");
            // creo el libro de excel con apache poi
            try (Workbook wb = new HSSFWorkbook()) {
                Sheet sheet = wb.createSheet("Lista productos");
                Row headerRow = sheet.createRow(0);
                headerRow.createCell(0).setCellValue("id");
                headerRow.createCell(1).setCellValue("nombre");
                headerRow.createCell(2).setCellValue("Categoria");
                headerRow.createCell(3).setCellValue("precio");

                //lleno con los datos las celdas
                int rowNum = 1; //empiezo en la fila 1
                for (Producto producto : productos) {
                    Row row = sheet.createRow(rowNum++);
                    row.createCell(0).setCellValue(producto.getIdProducto());
                    row.createCell(1).setCellValue(producto.getNombre());
                    row.createCell(2).setCellValue(producto.getCategoria());
                    row.createCell(3).setCellValue(producto.getPrecio());
                }
                wb.write(resp.getOutputStream());
            } catch (Exception e) {
                throw new ServletException("Error con el xls",e);
            }
        } else {
            resp.setContentType("text/html");
            resp.setCharacterEncoding("UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                //plantilla html
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset=\"UTF-8\">"); // Responsive
                out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">"); // Responsive
                out.println("<title>Lista de Productos</title>");
                out.println("<link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css\" rel=\"stylesheet\" integrity=\"sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH\" crossorigin=\"anonymous\">");
                out.println("<link rel=\"stylesheet\" href=\"https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css\">");
                out.println("</head>");
                out.println("<body>");
                out.println("<div class=\"container mt-4\">");
                if (mensajeFlash != null) {
                    out.println("<div class='alert alert-success alert-dismissible fade show' role='alert'>");
                    out.println(mensajeFlash);
                    out.println("<button type='button' class='btn-close' data-bs-dismiss='alert' aria-label='Close'></button>");
                    out.println("</div>");
                }
                out.println("<h1>Lista de Productos</h1>");

                //  LÓGICA  ENLACES
                if (isLoggedIn) {
                    // Si está logueado, mostramos bienvenida, link de excel y logout
                    out.println("<div class='alert alert-success'>Bienvenido, <b>" + usernameOptional.get() + "</b>!</div>");
                    out.println("<a href=\"" + req.getContextPath() + "/producto.xls" + "\" class='btn btn-success mb-2'>Exportar a Excel</a>");
                    out.println("<a href=\"" + req.getContextPath() + "/carro.jsp" + "\" class='btn btn-info ms-2'>Ver Carro</a>");
                    out.println("<a href=\"" + req.getContextPath() + "/factura-pdf" + "\" class='btn btn-danger ms-2'>Descargar Factura</a>");
                } else {
                    // Si no está logueado, mostramos link para loguearse
                    out.println("<a href='" + req.getContextPath() + "/login.html' class='btn btn-primary mb-2'>Iniciar Sesión</a>");
                }
                out.println("<table class=\"table table-striped table-hover table-bordered\">");
                out.println("<thead class=\"table-dark\">");// Añadí border para que se vea
                out.println("<tr>");
                out.println("<th>ID PRODUCTO</th>");
                out.println("<th>NOMBRE</th>");
                out.println("<th>CATEGORIA</th>");
                out.println("<th>PRECIO</th>");
                out.println("<th>AGREGAR</th>");
                out.println("</tr>");
                out.println("</thead>");



                //lleno mi tabla con los productos
                out.println("<tbody>");


                productos.forEach(p -> {
                    out.println("<tr>");
                    out.println("<td>"+p.getIdProducto()+"</td>");
                    out.println("<td>"+p.getNombre()+"</td>");
                    out.println("<td>"+p.getCategoria()+"</td>");

                    // LÓGICA PRECIO
                    // La lambda (p -> ...) puede acceder a la variable 'isLoggedIn'
                    if (isLoggedIn) {
                        out.println("<td>"+p.getPrecio()+"</td>");
                        out.println("<td><a href=\""
                                + req.getContextPath()
                                + "/agregar-carro?id=" + p.getIdProducto()
                                + "\" class='btn btn-primary btn-sm'><i class=\"bi bi-cart-plus\"></i></a></td>");
                    } else {
                        out.println("<td></td>");
                    }


                    out.println("</tr>");
                });
                out.println("</tbody>");
                out.println("</table>");
                out.println("</div>");

                out.println("</body>");
                out.println("</html>");
            }
        }
    }
}