<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 21/11/2025
  Time: 1:42
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Página no encontrada | Papelería</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <style>
        body {
            background-color: #f8f9fa;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            text-align: center;
        }
        .error-icon {
            font-size: 6rem;
            color: #dee2e6;
        }
        .error-code {
            font-size: 3rem;
            font-weight: 900;
            color: #0d6efd;
        }
    </style>
</head>
<body>

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="mb-4">
                <i class="bi bi-file-earmark-x error-icon"></i>
            </div>

            <h1 class="error-code">404</h1>
            <h3 class="fw-bold mb-3">¡Ups! Se nos perdió esta hoja</h3>
            <p class="text-muted mb-4">
                Parece que la página que buscas no existe o fue borrada.
                Revisa la URL o regresa a nuestro catálogo.
            </p>

            <a href="<%= request.getContextPath() %>/productos" class="btn btn-primary btn-lg rounded-pill px-5 shadow-sm">
                <i class="bi bi-arrow-left me-2"></i> Regresar a la Tienda
            </a>
        </div>
    </div>
</div>

</body>
</html>
