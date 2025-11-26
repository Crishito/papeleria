<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 11/11/2025
  Time: 19:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Iniciar Sesión | Papelería El Estudiante</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        body {
            /* Fondo con degradado suave */
            background: linear-gradient(120deg, #a1c4fd 0%, #c2e9fb 100%);
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .card-login {
            border: none;
            border-radius: 20px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.15);
            overflow: hidden;
            background-color: #fff;
            width: 100%;
            max-width: 400px;
        }

        .card-header-custom {
            background-color: #0d6efd; /* Azul Bootstrap */
            color: white;
            padding: 30px 20px;
            text-align: center;
            border-bottom: none;
        }

        .icon-circle {
            width: 80px;
            height: 80px;
            background-color: rgba(255, 255, 255, 0.2);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 15px;
            font-size: 2.5rem;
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
            padding-left: 0;
        }

        .btn-login {
            border-radius: 50px;
            padding: 12px;
            font-weight: bold;
            letter-spacing: 1px;
            text-transform: uppercase;
            transition: all 0.3s ease;
        }

        .btn-login:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(13, 110, 253, 0.3);
        }
    </style>
</head>
<body>

<div class="container">
    <div class="d-flex justify-content-center">
        <div class="card card-login animate__animated animate__fadeInDown">

            <div class="card-header-custom">
                <div class="icon-circle">
                    <i class="bi bi-person-fill"></i>
                </div>
                <h4 class="fw-bold mb-0">Bienvenido</h4>
                <small class="text-white-50">Papeleria 'El estudiante'</small>
            </div>

            <div class="card-body p-4">

                <%
                    String error = (String) request.getAttribute("error");
                    if (error != null) {
                %>
                <div class="alert alert-danger d-flex align-items-center p-2 mb-3 small" role="alert">
                    <i class="bi bi-exclamation-triangle-fill me-2"></i>
                    <div><%= error %></div>
                </div>
                <% } %>

                <form action="<%= request.getContextPath() %>/login" method="post">

                    <div class="mb-3">
                        <label for="username" class="form-label text-muted small fw-bold">USUARIO</label>
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-person text-primary"></i></span>
                            <input type="text" class="form-control" id="username" name="username" placeholder="Ingrese su usuario" required autofocus>
                        </div>
                    </div>

                    <div class="mb-4">
                        <label for="password" class="form-label text-muted small fw-bold">CONTRASEÑA</label>
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-lock-fill text-primary"></i></span>
                            <input type="password" class="form-control" id="password" name="password" placeholder="Ingrese su contraseña" required>
                        </div>
                    </div>

                    <div class="d-grid mb-3">
                        <button type="submit" class="btn btn-primary btn-login">
                            Ingresar
                        </button>
                    </div>

                    <div class="text-center">
                        <a href="<%= request.getContextPath() %>/" class="text-decoration-none text-secondary small">
                            <i class="bi bi-arrow-left"></i> Volver a la tienda
                        </a>
                    </div>

                    <div class="text-center mb-3">
                        <span class="text-muted small">¿No tienes cuenta?</span>
                        <a href="<%= request.getContextPath() %>/registro.jsp" class="fw-bold text-decoration-none">Regístrate aquí</a>
                    </div>


                </form>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>