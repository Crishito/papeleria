<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 13/11/2025
  Time: 19:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%-- [cite: 905] (Importamos las clases que vamos a usar) --%>
<%@ page import="com.david.web.app.manejodesesiones.models.DetalleCarro" %>
<%@ page import="com.david.web.app.manejodesesiones.models.ItemCarro" %>
<%@ page import="com.david.web.app.manejodesesiones.models.Producto" %>


<%
    DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Carro de Compras</title>
    <%-- ( Bootstrap) --%>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <h1>Carro de Compras</h1>

    <%-- getItems() --%>
    <% if (detalleCarro == null || detalleCarro.getItems().isEmpty()) { %>

    <div class="alert alert-warning">
        Lo sentimos, no hay productos en el carro de compras!
    </div>


    <% } else { %>

    <table class="table table-striped table-hover">
        <thead class="table-dark">
        <tr>
            <th>Id Producto</th>
            <th>Nombre</th>
            <th>Precio</th>
            <th>Cantidad</th>
            <th>Subtotal</th>
        </tr>
        </thead>
        <tbody>
        <%--  getItems() --%>
        <% for (ItemCarro item: detalleCarro.getItems()) { %>
        <tr>
            <td><%= item.getProducto().getIdProducto() %></td>
            <td><%= item.getProducto().getNombre() %></td>
            <td><%= item.getProducto().getPrecio() %></td>
            <td><%= item.getCantidad() %></td>
            <td><%= item.getSubtotal() %></td>
        </tr>
        <% } %>
        </tbody>
        <tfoot>
        <tr>
            <td colspan="4" style="text-align: right;"><strong>Subtotal:</strong></td>
            <%-- Usamos el nuevo método getSubtotal() --%>
            <td><strong><%= String.format("%.2f", detalleCarro.getSubtotal()) %></strong></td>
        </tr>
        <tr>
            <td colspan="4" style="text-align: right;"><strong>IVA (15%):</strong></td>
            <%-- Usamos el nuevo método getIva() --%>
            <td><strong><%= String.format("%.2f", detalleCarro.getIva()) %></strong></td>
        </tr>
        <tr class="table-dark">
            <td colspan="4" style="text-align: right;"><strong>Total:</strong></td>
            <%-- Usamos el nuevo método getTotal() --%>
            <td><strong><%= String.format("%.2f", detalleCarro.getTotal()) %></strong></td>
        </tr>
        </tfoot>
    </table>
    <% } %>

    <hr>

    <p>
        <%--  --%>
        <a href="<%=request.getContextPath()%>/producto.html" class="btn btn-primary">Seguir Comprando</a>
        <a href="<%=request.getContextPath()%>/index.html" class="btn btn-secondary ms-2">Volver al Inicio</a>
            <a href="<%=request.getContextPath()%>/factura-pdf" class="btn btn-danger ms-2">Descargar Factura</a>
    </p>

</div>
</body>
</html>
