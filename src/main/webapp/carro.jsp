<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.david.web.app.manejodesesiones.models.DetalleCarro" %>
<%@ page import="com.david.web.app.manejodesesiones.models.ItemCarro" %>
<%@ page import="java.util.List" %>

<%
    // RECUPERAMOS EL CARRO DE LA SESIÓN
    DetalleCarro carro = (DetalleCarro) session.getAttribute("carro");

    // Verificamos si existe o tiene items
    boolean hayProductos = (carro != null && carro.getItems() != null && !carro.getItems().isEmpty());
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Tu Carrito de Compras</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
</head>
<body>

<div class="container mt-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1><i class="bi bi-cart3"></i> Carrito de Compras</h1>
        <a href="<%= request.getContextPath() %>/productos" class="btn btn-outline-primary">
            <i class="bi bi-arrow-left"></i> Seguir Comprando
        </a>
    </div>

    <% if (hayProductos) { %>

    <div class="card shadow-sm">
        <div class="card-body p-0">
            <table class="table table-hover mb-0">
                <thead class="table-light">
                <tr>
                    <th>Producto</th>
                    <th>Precio Unit.</th>
                    <th class="text-center">Cantidad</th>
                    <th class="text-end">Total Item</th>
                </tr>
                </thead>
                <tbody>
                <% for (ItemCarro item : carro.getItems()) { %>
                <tr>
                    <td>
                        <strong><%= item.getProducto().getNombre() %></strong><br>
                        <small class="text-muted"><%= item.getProducto().getCategoria() != null ? item.getProducto().getCategoria().getNombre() : "" %></small>
                    </td>
                    <td>$ <%= String.format("%.2f", item.getProducto().getPrecioVenta()) %></td>
                    <td class="text-center"><span class="badge bg-light text-dark border"><%= item.getCantidad() %></span></td>
                    <td class="text-end fw-bold">$ <%= String.format("%.2f", item.getSubtotal()) %></td>
                </tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <div class="row mt-4">
        <div class="col-md-5 offset-md-7">
            <div class="card bg-light">
                <div class="card-body">
                    <div class="d-flex justify-content-between mb-2">
                        <span>Subtotal:</span>
                        <strong>$ <%= String.format("%.2f", carro.getSubtotal()) %></strong>
                    </div>
                    <div class="d-flex justify-content-between mb-2">
                        <span>IVA (15%):</span>
                        <strong>$ <%= String.format("%.2f", carro.getIva()) %></strong>
                    </div>
                    <hr>
                    <div class="d-flex justify-content-between fs-4 fw-bold text-success">
                        <span>Total a Pagar:</span>
                        <span>$ <%= String.format("%.2f", carro.getTotal()) %></span>
                    </div>

                    <div class="d-grid gap-2 mt-3">
                        <a href="<%= request.getContextPath() %>/factura-pdf" class="btn btn-success btn-lg">
                            <i class="bi bi-receipt"></i> Generar Factura y Pagar
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <% } else { %>

    <div class="alert alert-warning text-center p-5">
        <i class="bi bi-cart-x display-1"></i>
        <h2 class="mt-3">Tu carrito está vacío</h2>
        <p class="lead">¡Agrega algunos productos interesantes!</p>
        <a href="<%= request.getContextPath() %>/productos" class="btn btn-primary mt-2">Ir a la Tienda</a>
    </div>

    <% } %>

</div>

</body>
</html>