<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 21/11/2025
  Time: 1:58
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Registro | Papelería El Estudiante</title>

  <link rel="icon" href="https://cdn-icons-png.flaticon.com/512/167/167707.png" type="image/png">

  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;700&display=swap" rel="stylesheet">

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

  <style>
    body {
      /* Mismo fondo que el Login para consistencia */
      background: linear-gradient(120deg, #a1c4fd 0%, #c2e9fb 100%);
      height: 100vh;
      display: flex;
      align-items: center;
      justify-content: center;
      font-family: 'Poppins', sans-serif;
    }

    .card-register {
      border: none;
      border-radius: 20px;
      box-shadow: 0 15px 35px rgba(0,0,0,0.15);
      overflow: hidden;
      background-color: #fff;
      width: 100%;
      max-width: 500px; /* Un poco más ancho que el login */
    }

    .register-header {
      background-color: #0d6efd;
      color: white;
      padding: 25px;
      text-align: center;
    }

    .icon-circle {
      width: 60px;
      height: 60px;
      background-color: rgba(255, 255, 255, 0.2);
      border-radius: 50%;
      display: flex;
      align-items: center;
      justify-content: center;
      margin: 0 auto 10px;
      font-size: 1.8rem;
    }

    .form-control:focus {
      box-shadow: none;
      border-color: #0d6efd;
    }

    .input-group-text {
      background-color: #f8f9fa;
      border-right: none;
    }
    .form-control {
      border-left: none;
    }

    .btn-register {
      border-radius: 50px;
      padding: 12px;
      font-weight: bold;
      text-transform: uppercase;
      letter-spacing: 1px;
      transition: transform 0.2s;
    }
    .btn-register:hover {
      transform: translateY(-2px);
      box-shadow: 0 5px 15px rgba(13, 110, 253, 0.3);
    }
  </style>
</head>
<body>

<div class="container">
  <div class="row justify-content-center">
    <div class="col-md-7 col-lg-5">
      <div class="card card-register animate__animated animate__fadeInUp">

        <div class="register-header">
          <div class="icon-circle">
            <i class="bi bi-person-plus-fill"></i>
          </div>
          <h4 class="fw-bold mb-0">Crear Cuenta</h4>
          <small class="text-white-50">Únete a Papelería El Estudiante</small>
        </div>

        <div class="card-body p-4">

          <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
          %>
          <div class="alert alert-danger d-flex align-items-center p-2 mb-3 small" role="alert">
            <i class="bi bi-exclamation-circle-fill me-2"></i>
            <div><%= error %></div>
          </div>
          <% } %>

          <form action="<%= request.getContextPath() %>/registro" method="post">

            <div class="row g-2 mb-3">
              <div class="col-6">
                <label class="form-label small text-muted fw-bold">NOMBRE</label>
                <input type="text" name="nombre" class="form-control" placeholder="Ej: Juan" required autofocus>
              </div>
              <div class="col-6">
                <label class="form-label small text-muted fw-bold">APELLIDO</label>
                <input type="text" name="apellido" class="form-control" placeholder="Ej: Pérez" required>
              </div>
            </div>

            <div class="mb-3">
              <label class="form-label small text-muted fw-bold">USUARIO / EMAIL</label>
              <div class="input-group">
                <span class="input-group-text"><i class="bi bi-envelope text-primary"></i></span>
                <input type="text" name="username" class="form-control" placeholder="juan123" required>
              </div>
            </div>

            <div class="mb-4">
              <label class="form-label small text-muted fw-bold">CONTRASEÑA</label>
              <div class="input-group">
                <span class="input-group-text"><i class="bi bi-key-fill text-primary"></i></span>
                <input type="password" name="password" class="form-control" placeholder="Mínimo 5 caracteres" required>
              </div>
            </div>

            <div class="d-grid mb-3">
              <button type="submit" class="btn btn-primary btn-register">
                Registrarse
              </button>
            </div>

            <div class="text-center border-top pt-3">
              <span class="text-muted small">¿Ya tienes cuenta?</span>
              <a href="<%= request.getContextPath() %>/login.jsp" class="text-decoration-none fw-bold ms-1">
                Ingresa aquí
              </a>
            </div>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
