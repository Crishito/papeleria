<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 26/11/2025
  Time: 3:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="com.david.web.app.sistemapapeleria.models.Venta" %>

<%
    // Recuperamos la lista de ventas
    List<Venta> ventas = (List<Venta>) request.getAttribute("ventas");

    // Cálculos rápidos para el resumen superior
    double totalDia = 0.0;
    int totalTransacciones = 0;

    if (ventas != null) {
        totalTransacciones = ventas.size();
        for (Venta v : ventas) {
            totalDia += v.getTotal();
        }
    }

    // Formateador de hora
    DateTimeFormatter horaFmt = DateTimeFormatter.ofPattern("HH:mm a");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Reporte de Ventas | Admin</title>

    <link rel="icon" href="https://cdn-icons-png.flaticon.com/512/167/167707.png" type="image/png">

    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;700&display=swap" rel="stylesheet">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background-color: #f8f9fa;
        }
        .bg-header {
            background: linear-gradient(to right, #198754, #20c997); /* Verde dinero */
            color: white;
            padding: 3rem 0;
            margin-bottom: -3rem; /* Efecto solapado */
        }
        .stat-card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.08);
            transition: transform 0.2s;
        }
        .stat-card:hover { transform: translateY(-3px); }

        .table-card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 0 20px rgba(0,0,0,0.05);
            overflow: hidden;
        }
        .btn-print {
            background-color: rgba(255,255,255,0.2);
            color: white;
            border: none;
        }
        .btn-print:hover { background-color: rgba(255,255,255,0.3); color: white; }
    </style>
</head>
<body>

<nav class="navbar navbar-dark bg-dark shadow-sm">
    <div class="container">
        <a class="navbar-brand fw-bold" href="<%= request.getContextPath() %>/admin/dashboard">
            <i class="bi bi-speedometer2"></i> Dashboard Admin
        </a>
        <a href="<%= request.getContextPath() %>/admin/dashboard" class="btn btn-outline-light btn-sm">
            <i class="bi bi-arrow-left"></i> Volver
        </a>
    </div>
</nav>

<div class="bg-header">
    <div class="container">
        <div class="d-flex justify-content-between align-items-start">
            <div>
                <h2 class="fw-bold mb-1">Reporte de Ventas</h2>
                <p class="opacity-75 mb-4"><i class="bi bi-calendar-event"></i> Movimientos de Hoy</p>
            </div>
            <button onclick="window.print()" class="btn btn-print btn-sm">
                <i class="bi bi-printer-fill"></i> Imprimir Reporte
            </button>
        </div>
    </div>
</div>

<div class="container" style="margin-top: 20px;">

    <div class="row g-4 mb-4">
        <div class="col-md-6">
            <div class="card stat-card">
                <div class="card-body p-4 d-flex align-items-center">
                    <div class="bg-success bg-opacity-10 p-3 rounded-circle me-3 text-success">
                        <i class="bi bi-currency-dollar fs-3"></i>
                    </div>
                    <div>
                        <h6 class="text-uppercase text-muted small fw-bold mb-1">Ingresos Totales</h6>
                        <h3 class="mb-0 fw-bold text-success">$<%= String.format("%.2f", totalDia) %></h3>
                    </div>
                </div>
            </div>
        </div>

        <div class="col-md-6">
            <div class="card stat-card">
                <div class="card-body p-4 d-flex align-items-center">
                    <div class="bg-primary bg-opacity-10 p-3 rounded-circle me-3 text-primary">
                        <i class="bi bi-receipt fs-3"></i>
                    </div>
                    <div>
                        <h6 class="text-uppercase text-muted small fw-bold mb-1">Transacciones</h6>
                        <h3 class="mb-0 fw-bold text-dark"><%= totalTransacciones %></h3>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <div class="card table-card mb-5">
        <div class="card-header bg-white py-3 px-4 border-bottom">
            <h5 class="mb-0 fw-bold text-secondary"><i class="bi bi-list-check"></i> Desglose de Facturas</h5>
        </div>
        <div class="card-body p-0">
            <div class="table-responsive">
                <table class="table table-hover align-middle mb-0">
                    <thead class="table-light">
                    <tr>
                        <th class="ps-4"># ID</th>
                        <th><i class="bi bi-clock"></i> Hora</th>
                        <th><i class="bi bi-person"></i> Vendedor</th>
                        <th class="text-end">Total</th>
                        <th class="text-center">Comprobante</th>
                    </tr>
                    </thead>
                    <tbody>
                    <% if (ventas != null && !ventas.isEmpty()) {
                        for (Venta v : ventas) { %>
                    <tr>
                        <td class="ps-4 fw-bold text-secondary">#<%= v.getIdVenta() %></td>
                        <td><%= v.getFecha().format(horaFmt) %></td>
                        <td>
                                    <span class="badge bg-light text-dark border">
                                        <%= (v.getNombreUsuario() != null) ? v.getNombreUsuario() : "Desconocido" %>
                                    </span>
                        </td>
                        <td class="text-end fw-bold text-success">$<%= String.format("%.2f", v.getTotal()) %></td>
                        <td class="text-center">
                            <a href="<%= request.getContextPath() %>/factura-pdf?id=<%= v.getIdVenta() %>"
                               class="btn btn-sm btn-outline-primary rounded-pill px-3">
                                <i class="bi bi-file-earmark-arrow-down-fill"></i> PDF
                            </a>
                        </td>
                    </tr>
                    <%   }
                    } else { %>
                    <tr>
                        <td colspan="5" class="text-center py-5 text-muted">
                            <i class="bi bi-inbox fs-1 d-block mb-3 opacity-50"></i>
                            No se han registrado ventas el día de hoy.
                        </td>
                    </tr>
                    <% } %>
                    </tbody>
                </table>
            </div>
        </div>
        <% if (ventas != null && !ventas.isEmpty()) { %>
        <div class="card-footer bg-white text-center py-3 text-muted small">
            Fin del reporte
        </div>
        <% } %>
    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
