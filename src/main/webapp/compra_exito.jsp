<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 26/11/2025
  Time: 2:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // Recuperamos el ID de la venta de la URL
    String idVenta = request.getParameter("id");
    if (idVenta == null) {
        response.sendRedirect("productos"); // Si entran sin ID, los sacamos
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>¡Compra Exitosa!</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;700&display=swap" rel="stylesheet">
    <style>
        body { font-family: 'Poppins', sans-serif; background-color: #f8f9fa; }
        .success-card { border: none; border-radius: 20px; box-shadow: 0 10px 30px rgba(0,0,0,0.1); text-align: center; padding: 3rem; }
        .icon-success { font-size: 5rem; color: #198754; margin-bottom: 1rem; }
    </style>
</head>
<body>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-8 col-lg-6">

            <div class="card success-card animate__animated animate__fadeInUp">
                <i class="bi bi-check-circle-fill icon-success"></i>

                <h2 class="fw-bold text-success mb-3">¡Gracias por tu compra!</h2>
                <p class="text-muted mb-4">
                    Tu pedido <strong>#<%= idVenta %></strong> ha sido procesado correctamente.
                    Hemos descontado los productos del inventario.
                </p>

                <div class="alert alert-light border border-success text-success mb-4">
                    <i class="bi bi-file-earmark-arrow-down"></i> Tu factura se está descargando automáticamente...
                </div>

                <div class="d-grid gap-2">
                    <a href="<%= request.getContextPath() %>/factura-pdf?id=<%= idVenta %>" class="btn btn-outline-success btn-lg">
                        <i class="bi bi-download"></i> Descargar Factura Otra Vez
                    </a>

                    <a href="<%= request.getContextPath() %>/productos" class="btn btn-primary btn-lg mt-2">
                        <i class="bi bi-shop"></i> Volver a la Tienda
                    </a>
                </div>
            </div>

        </div>
    </div>
</div>

<script>
    window.onload = function() {
        // Esperamos 1 segundo para que el usuario vea el mensaje y luego bajamos el PDF
        setTimeout(function() {
            window.location.href = "<%= request.getContextPath() %>/factura-pdf?id=<%= idVenta %>";
        }, 1000);
    };
</script>

</body>
</html>
