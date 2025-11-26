<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 21/11/2025
  Time: 1:21
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  String username = (String) session.getAttribute("username");
  String contador = (String) request.getAttribute("contadorVisitas");
  if (contador == null) contador = "1"; // Por si acaso
%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Bienvenido - Papelería El Estudiante</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
  <style>
    body {
      background-color: #f8f9fa;
    }
    .welcome-card {
      border: none;
      border-radius: 15px;
      box-shadow: 0 0.5rem 1rem rgba(0, 0, 0, 0.15);
      background: white;
      overflow: hidden;
    }
    .welcome-header {
      background: linear-gradient(45deg, #0d6efd, #0a58ca);
      color: white;
      padding: 2rem;
      text-align: center;
    }
  </style>
</head>
<body>

<div class="container mt-5">
  <div class="row justify-content-center">
    <div class="col-md-8 col-lg-6">

      <div class="card welcome-card text-center">

        <div class="welcome-header">
          <i class="bi bi-person-check-fill" style="font-size: 3rem;"></i>
          <h2 class="mt-2">¡Hola, <%= username %>!</h2>
          <p class="mb-0">Has iniciado sesión correctamente</p>
        </div>

        <div class="card-body p-5">
          <div class="alert alert-success d-flex align-items-center justify-content-center" role="alert">
            <i class="bi bi-graph-up-arrow me-2 fs-4"></i>
            <div>
              Has ingresado al sistema <strong><%= contador %></strong> veces.
            </div>
          </div>

          <p class="card-text text-muted mt-4">
            ¿Qué deseas hacer hoy en la Papelería?
          </p>

          <div class="d-grid gap-3 d-sm-flex justify-content-sm-center mt-4">
            <a href="<%= request.getContextPath() %>/productos" class="btn btn-primary btn-lg px-4 gap-3">
              <i class="bi bi-shop"></i> Ir al Catálogo
            </a>
            <a href="<%= request.getContextPath() %>/logout" class="btn btn-outline-danger btn-lg px-4">
              <i class="bi bi-box-arrow-right"></i> Cerrar Sesión
            </a>
          </div>
        </div>

        <div class="card-footer text-muted py-3">
          Sistema de Gestión "El Estudiante"
        </div>
      </div>

    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
