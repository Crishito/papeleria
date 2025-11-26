<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 26/11/2025
  Time: 4:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="com.david.web.app.sistemapapeleria.models.Venta" %>

<%
  List<Venta> historial = (List<Venta>) request.getAttribute("historial");
  // Formato bonito para la fecha
  DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm a");
%>

<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Mis Pedidos</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
  <style>body { font-family: 'Poppins', sans-serif; background-color: #f8f9fa; }</style>
</head>
<body>

<div class="container mt-5">
  <div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold text-secondary"><i class="bi bi-clock-history"></i> Mis Pedidos</h2>
    <a href="<%= request.getContextPath() %>/productos" class="btn btn-outline-primary">
      <i class="bi bi-arrow-left"></i> Volver a la Tienda
    </a>
  </div>

  <div class="card shadow-sm border-0 rounded-4 overflow-hidden">
    <table class="table table-hover align-middle mb-0">
      <thead class="table-light">
      <tr>
        <th class="ps-4"># Orden</th>
        <th>Fecha</th>
        <th>Total</th>
        <th class="text-center">Acción</th>
      </tr>
      </thead>
      <tbody>
      <% if (historial != null && !historial.isEmpty()) {
        for (Venta v : historial) { %>
      <tr>
        <td class="ps-4 fw-bold text-primary">#<%= v.getIdVenta() %></td>
        <td><%= v.getFecha().format(fmt) %></td>
        <td class="fw-bold text-success">$<%= String.format("%.2f", v.getTotal()) %></td>
        <td class="text-center">
          <a href="<%= request.getContextPath() %>/factura-pdf?id=<%= v.getIdVenta() %>"
             class="btn btn-sm btn-outline-danger rounded-pill px-3">
            <i class="bi bi-file-earmark-pdf-fill"></i> Descargar PDF
          </a>
        </td>
      </tr>
      <% }} else { %>
      <tr>
        <td colspan="4" class="text-center py-5 text-muted">
          <i class="bi bi-cart-x display-4 d-block mb-3"></i>
          Aún no has realizado ninguna compra.
        </td>
      </tr>
      <% } %>
      </tbody>
    </table>
  </div>
</div>

</body>
</html>
