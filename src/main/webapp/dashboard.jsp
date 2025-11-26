<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 26/11/2025
  Time: 2:13
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  // Recuperamos datos
  String username = (String) session.getAttribute("username");
  // Usamos valores por defecto 0 si vienen nulos (seguridad visual)
  Integer ventasHoy = (request.getAttribute("ventasHoy") != null) ? (Integer) request.getAttribute("ventasHoy") : 0;
  Double dineroHoy = (request.getAttribute("dineroHoy") != null) ? (Double) request.getAttribute("dineroHoy") : 0.0;
  Integer bajoStock = (request.getAttribute("bajoStock") != null) ? (Integer) request.getAttribute("bajoStock") : 0;
%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Dashboard Admin | Papelería</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;700&display=swap" rel="stylesheet">
  <style>
    body { font-family: 'Poppins', sans-serif; background-color: #f8f9fa; }
    .stat-card { border: none; border-radius: 15px; color: white; transition: transform 0.3s; }
    .stat-card:hover { transform: translateY(-5px); }
    .icon-large { font-size: 3rem; opacity: 0.8; }
    .bg-gradient-primary { background: linear-gradient(45deg, #0d6efd, #0a58ca); }
    .bg-gradient-success { background: linear-gradient(45deg, #198754, #146c43); }
    .bg-gradient-warning { background: linear-gradient(45deg, #ffc107, #ffca2c); color: #333 !important; }
  </style>
</head>
<body>

<nav class="navbar navbar-dark bg-dark mb-4">
  <div class="container">
    <a class="navbar-brand fw-bold" href="#">
      <i class="bi bi-speedometer2"></i> Panel de Control
    </a>
    <div class="d-flex gap-3">
      <a href="<%= request.getContextPath() %>/productos" class="btn btn-outline-light btn-sm">Ir a la Tienda</a>
      <a href="<%= request.getContextPath() %>/logout" class="btn btn-danger btn-sm">Cerrar Sesión</a>
    </div>
  </div>
</nav>

<div class="container">
  <h2 class="mb-4 fw-bold text-secondary">Resumen del Día</h2>

  <div class="row g-4 mb-5">

    <div class="col-md-4">
      <a href="<%= request.getContextPath() %>/admin/ventas-hoy" class="text-decoration-none">

        <div class="card stat-card bg-gradient-primary p-3 shadow">
          <div class="card-body d-flex justify-content-between align-items-center">
            <div>
              <h6 class="text-uppercase mb-1">Ventas Hoy</h6>
              <h1 class="display-4 fw-bold mb-0"><%= ventasHoy %></h1>
            </div>
            <i class="bi bi-receipt icon-large"></i>
          </div>
        </div>

      </a>
    </div>

    <div class="col-md-4">
      <div class="card stat-card bg-gradient-success p-3 shadow">
        <div class="card-body d-flex justify-content-between align-items-center">
          <div>
            <h6 class="text-uppercase mb-1">Ingresos Hoy</h6>
            <h1 class="display-4 fw-bold mb-0">$<%= String.format("%.2f", dineroHoy) %></h1>
          </div>
          <i class="bi bi-currency-dollar icon-large"></i>
        </div>
      </div>
    </div>

    <div class="col-md-4">
      <a href="<%= request.getContextPath() %>/productos?filtro=bajo_stock" class="text-decoration-none">

        <div class="card stat-card bg-gradient-warning p-3 shadow">
          <div class="card-body d-flex justify-content-between align-items-center">
            <div>
              <h6 class="text-uppercase mb-1">Stock Crítico</h6>
              <h1 class="display-4 fw-bold mb-0"><%= bajoStock %></h1>
              <small>Productos por agotarse</small>
            </div>
            <i class="bi bi-exclamation-triangle-fill icon-large"></i>
          </div>
        </div>

      </a>
    </div>
  </div>

  <div class="card shadow-sm border-0 rounded-4">
    <div class="card-header bg-white py-3">
      <h5 class="mb-0 fw-bold"><i class="bi bi-lightning-charge"></i> Acciones Rápidas</h5>
    </div>
    <div class="card-body p-4">
      <div class="d-flex gap-3 flex-wrap">
        <a href="<%= request.getContextPath() %>/productos-form" class="btn btn-primary btn-lg">
          <i class="bi bi-plus-circle"></i> Nuevo Producto
        </a>
        <a href="<%= request.getContextPath() %>/productos" class="btn btn-outline-dark btn-lg">
          <i class="bi bi-list-ul"></i> Gestionar Inventario
        </a>
      </div>
    </div>
  </div>

</div>

</body>
</html>
