
<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 19/11/2025
  Time: 17:43
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.david.web.app.manejodesesiones.models.Producto" %>

<%
  // 1. RECUPERAMOS LOS DATOS QUE ENVIÓ EL SERVLET
  // Usamos Java normal para sacar la lista y las banderas de sesión
  List<Producto> productos = (List<Producto>) request.getAttribute("productos");
  if (productos == null) {
    productos = new ArrayList<>(); // Evitamos error si la lista viene nula
  }

  // Recuperamos mensaje flash y estado de login
  String mensajeFlash = (String) request.getAttribute("mensajeFlash");
  Boolean isLoggedInObj = (Boolean) request.getAttribute("isLoggedIn");
  boolean isLoggedIn = (isLoggedInObj != null && isLoggedInObj); // Convertimos a boolean primitivo
  String username = (String) request.getAttribute("username");
%>

<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Lista de Productos</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
</head>
<body>

<div class="container mt-4">

  <% if (mensajeFlash != null && !mensajeFlash.isEmpty()) { %>
  <div class="alert alert-success alert-dismissible fade show" role="alert">
    <%= mensajeFlash %>
    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
  </div>
  <% } %>

  <h1>Lista de Productos</h1>

  <div class="mb-3">
    <% if (isLoggedIn) { %>
    <div class="alert alert-info">
      Bienvenido, <b><%= username %></b>!
    </div>
    <a href="<%= request.getContextPath() %>/producto.xls" class="btn btn-success">Exportar a Excel</a>
    <a href="<%= request.getContextPath() %>/carro.jsp" class="btn btn-info ms-2">Ver Carro</a>
    <a href="<%= request.getContextPath() %>/logout" class="btn btn-outline-danger ms-2">Cerrar Sesión</a>
    <% } else { %>
    <a href="<%= request.getContextPath() %>/login.html" class="btn btn-primary">Iniciar Sesión</a>
    <% } %>
  </div>

  <table class="table table-striped table-hover table-bordered">
    <thead class="table-dark">
    <tr>
      <th>ID</th>
      <th>NOMBRE</th>
      <th>CATEGORIA</th>
      <th>PRECIO</th>
      <th>ACCION</th>
    </tr>
    </thead>
    <tbody>
    <%
      for (Producto p : productos) {
    %>
    <tr>
      <td><%= p.getIdProducto() %></td>
      <td><%= p.getNombre() %></td>

      <td>
        <% if (p.getCategoria() != null) { %>
        <%= p.getCategoria().getNombre() %>
        <% } else { %>
        <span class="text-muted">---</span>
        <% } %>
      </td>

      <% if (isLoggedIn) { %>
      <td>$ <%= p.getPrecioVenta() %></td>
      <td class="text-center">
        <a href="<%= request.getContextPath() %>/agregar-carro?id=<%= p.getIdProducto() %>"
           class="btn btn-primary btn-sm">
          <i class="bi bi-cart-plus"></i> Agregar
        </a>
      </td>
      <% } else { %>
      <td><span class="badge bg-secondary">Oculto</span></td>
      <td class="text-center">
        <small class="text-muted">Inicia sesión</small>
      </td>
      <% } %>
    </tr>
    <%
      } // Cierre del for
    %>

    <% if (productos.isEmpty()) { %>
    <tr>
      <td colspan="5" class="text-center">No hay productos registrados en la base de datos.</td>
    </tr>
    <% } %>
    </tbody>
  </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
