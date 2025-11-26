<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.david.web.app.sistemapapeleria.models.DetalleCarro" %>
<%@ page import="com.david.web.app.sistemapapeleria.models.ItemCarro" %>
<%@ page import="java.util.List" %>

<%
    // 1. RECUPERAR SESIÓN Y CARRITO
    DetalleCarro carro = (DetalleCarro) session.getAttribute("carro");
    boolean hayProductos = (carro != null && carro.getItems() != null && !carro.getItems().isEmpty());

    // Datos para el Navbar
    String username = (String) session.getAttribute("username");
    boolean isLogged = (username != null);

    // Recuperar mensaje flash (Si decidimos enviar mensajes al actualizar el carro)
    String mensajeFlash = (String) session.getAttribute("mensajeFlash");
    if (mensajeFlash != null) {
        session.removeAttribute("mensajeFlash");
    }
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Carrito de Compras | Papelería El Estudiante</title>

    <link rel="icon" href="https://cdn-icons-png.flaticon.com/512/167/167707.png" type="image/png">

    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;700&display=swap" rel="stylesheet">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        body {
            background-color: #f8f9fa;
            font-family: 'Poppins', sans-serif;
        }

        /* Estilo para la imagen pequeña del producto */
        .img-cart {
            width: 80px;
            height: 80px;
            object-fit: contain;
            border: 1px solid #dee2e6;
            border-radius: 10px;
            padding: 5px;
            background: #fff;
        }

        /* Tarjeta de Resumen Pegajosa (Sticky) */
        .summary-card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 0.5rem 1rem rgba(0,0,0,0.05);
            background-color: white;
            position: sticky;
            top: 20px;
        }

        /* Botones de cantidad */
        .btn-qty { width: 35px; font-weight: bold; }
        .btn-checkout { border-radius: 50px; padding: 12px 20px; font-weight: bold; letter-spacing: 0.5px; }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm mb-4">
    <div class="container">
        <a class="navbar-brand fw-bold" href="<%= request.getContextPath() %>/productos">
            <i class="bi bi-pencil-square"></i> El Estudiante
        </a>
        <div class="ms-auto text-white d-flex align-items-center gap-3">
            <% if (isLogged) { %>
            <small class="d-none d-md-block">Hola, <strong><%= username %></strong></small>
            <a href="<%= request.getContextPath() %>/logout" class="btn btn-sm btn-outline-light"><i class="bi bi-box-arrow-right"></i> Salir</a>
            <% } %>
        </div>
    </div>
</nav>

<div class="container pb-5">

    <% if (mensajeFlash != null) { %>
    <div class="alert alert-success alert-dismissible fade show shadow-sm mb-4" role="alert">
        <i class="bi bi-info-circle-fill me-2"></i> <%= mensajeFlash %>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
    <% } %>

    <% if (hayProductos) { %>

    <div class="row">
        <div class="col-lg-8">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h4 class="fw-bold mb-0 text-secondary">Tu Carrito (<%= carro.getItems().size() %> items)</h4>
                <a href="<%= request.getContextPath() %>/productos" class="text-decoration-none">
                    <i class="bi bi-arrow-left"></i> Seguir comprando
                </a>
            </div>

            <div class="card border-0 shadow-sm rounded-4 overflow-hidden mb-4">
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light">
                        <tr>
                            <th class="ps-4">Producto</th>
                            <th class="text-center">Cantidad</th>
                            <th class="text-end">Precio</th>
                            <th class="text-end pe-4">Total</th>
                            <th class="text-center"></th>
                        </tr>
                        </thead>
                        <tbody>
                        <% for (ItemCarro item : carro.getItems()) { %>
                        <tr>
                            <td class="ps-4 py-3">
                                <div class="d-flex align-items-center">
                                    <img src="<%= (item.getProducto().getImagenUrl() != null && !item.getProducto().getImagenUrl().isEmpty())
                                                        ? item.getProducto().getImagenUrl()
                                                        : "https://dummyimage.com/100x100/dee2e6/6c757d.jpg" %>"
                                         alt="img" class="img-cart me-3">
                                    <div>
                                        <h6 class="mb-1 fw-bold text-dark"><%= item.getProducto().getNombre() %></h6>
                                        <small class="text-muted text-uppercase" style="font-size: 0.75rem;">
                                            <%= (item.getProducto().getCategoria() != null) ? item.getProducto().getCategoria().getNombre() : "General" %>
                                        </small>
                                    </div>
                                </div>
                            </td>

                            <td class="text-center">
                                <div class="btn-group btn-group-sm" role="group">
                                    <a href="<%= request.getContextPath() %>/actualizar-carro?id=<%= item.getProducto().getIdProducto() %>&accion=restar"
                                       class="btn btn-outline-secondary btn-qty" title="Disminuir">
                                        -
                                    </a>

                                    <button type="button" class="btn btn-outline-secondary fw-bold px-3 text-dark" disabled>
                                        <%= item.getCantidad() %>
                                    </button>

                                    <a href="<%= request.getContextPath() %>/actualizar-carro?id=<%= item.getProducto().getIdProducto() %>&accion=sumar"
                                       class="btn btn-outline-secondary btn-qty" title="Aumentar">
                                        +
                                    </a>
                                </div>
                            </td>

                            <td class="text-end text-muted">
                                $<%= String.format("%.2f", item.getProducto().getPrecioVenta()) %>
                            </td>

                            <td class="text-end fw-bold pe-4 text-dark">
                                $<%= String.format("%.2f", item.getSubtotal()) %>
                            </td>

                            <td class="text-center">
                                <a href="<%= request.getContextPath() %>/actualizar-carro?id=<%= item.getProducto().getIdProducto() %>&accion=eliminar"
                                   class="btn btn-link text-danger p-0" title="Eliminar producto">
                                    <i class="bi bi-trash3-fill"></i>
                                </a>
                            </td>
                        </tr>
                        <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

        <div class="col-lg-4">
            <div class="summary-card p-4">
                <h5 class="fw-bold mb-4 border-bottom pb-2">Resumen de la Orden</h5>

                <div class="d-flex justify-content-between mb-2">
                    <span class="text-muted">Subtotal</span>
                    <span class="fw-bold">$<%= String.format("%.2f", carro.getSubtotal()) %></span>
                </div>
                <div class="d-flex justify-content-between mb-3">
                    <span class="text-muted">IVA (15%)</span>
                    <span class="fw-bold text-danger">+$<%= String.format("%.2f", carro.getIva()) %></span>
                </div>

                <div class="alert alert-success py-2 px-3 small mb-3">
                    <i class="bi bi-truck"></i> Envío <strong>Gratis</strong>
                </div>

                <hr class="my-3">

                <div class="d-flex justify-content-between align-items-center mb-4">
                    <span class="h5 fw-bold mb-0">Total a Pagar</span>
                    <span class="h3 fw-bold text-primary mb-0">$<%= String.format("%.2f", carro.getTotal()) %></span>
                </div>

                <div class="d-grid gap-2">
                    <a href="<%= request.getContextPath() %>/procesar-compra" class="btn btn-success btn-checkout shadow">
                        <i class="bi bi-file-earmark-arrow-down-fill me-2"></i> Generar Factura
                    </a>

                    <button class="btn btn-outline-primary btn-checkout mt-2" disabled>
                        <i class="bi bi-credit-card me-2"></i> Pagar Online
                    </button>
                </div>

                <div class="text-center mt-3">
                    <small class="text-muted" style="font-size: 0.8rem;">
                        <i class="bi bi-shield-lock-fill"></i> Compra 100% Segura
                    </small>
                </div>
            </div>
        </div>
    </div>

    <% } else { %>

    <div class="text-center py-5 animate__animated animate__fadeIn">
        <div class="mb-4">
            <div class="bg-white rounded-circle shadow-sm d-inline-flex align-items-center justify-content-center" style="width: 180px; height: 180px;">
                <i class="bi bi-cart-x text-muted" style="font-size: 5rem;"></i>
            </div>
        </div>
        <h2 class="fw-bold text-secondary">Tu carrito está vacío</h2>
        <p class="text-muted mb-4">¡No dejes escapar los mejores útiles escolares!</p>
        <a href="<%= request.getContextPath() %>/productos" class="btn btn-primary btn-lg px-5 rounded-pill shadow-sm">
            <i class="bi bi-arrow-left me-2"></i> Ir al Catálogo
        </a>
    </div>

    <% } %>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>