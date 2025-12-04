<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.david.web.app.sistemapapeleria.models.Producto" %>

<%
  // 1. RECUPERAR DATOS DEL SERVLET
  List<Producto> productos = (List<Producto>) request.getAttribute("productos");
  if (productos == null) {
    productos = new ArrayList<>();
  }

  // 2. GESTIÓN DE SESIÓN Y ROLES
  Boolean isLoggedInObj = (Boolean) request.getAttribute("isLoggedIn");
  boolean isLoggedIn = (isLoggedInObj != null && isLoggedInObj);

  String nombreUsuario = (String) session.getAttribute("nombre");
  if (nombreUsuario == null) {
    nombreUsuario = (String) session.getAttribute("username");
  }

  boolean isLogged = (session.getAttribute("username") != null);
  String rol = (String) session.getAttribute("rol");
  boolean isAdmin = "admin".equals(rol); // Verificamos si es administrador

  // 3. MENSAJE FLASH (Confirmaciones)
  String mensajeFlash = (String) session.getAttribute("mensajeFlash");
  if (mensajeFlash != null) {
    session.removeAttribute("mensajeFlash");
  }
%>

<!DOCTYPE html>
<html> lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Catálogo | Papelería El Estudiante</title>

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
    .card-img-top {
      height: 200px;
      object-fit: contain;
      padding: 20px;
      background-color: white;
      border-bottom: 1px solid #f0f0f0;
    }
    .card {
      transition: transform 0.2s;
      border: none;
    }
    .card:hover {
      transform: translateY(-5px);
      box-shadow: 0 10px 20px rgba(0,0,0,0.1) !important;
    }
  </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary sticky-top shadow-sm mb-4">
  <div class="container">
    <a class="navbar-brand fw-bold" href="<%= request.getContextPath() %>/index.jsp">
      <i class="bi bi-pencil-square"></i> El Estudiante
    </a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarScroll">
      <span class="navbar-toggler-icon"></span>
    </button>

    <div class="collapse navbar-collapse" id="navbarScroll">
      <form class="d-flex mx-auto my-2 my-lg-0 w-50" role="search" action="<%= request.getContextPath() %>/productos" method="get">
        <div class="input-group">
          <input class="form-control" type="search" name="q" placeholder="Buscar útiles..." aria-label="Search">
          <button class="btn btn-light text-primary fw-bold" type="submit">Buscar</button>
        </div>
      </form>

      <div class="d-flex align-items-center gap-2">
        <% if (isAdmin) { %>
        <a href="<%= request.getContextPath() %>/admin/dashboard" class="btn btn-dark btn-sm shadow-sm me-2">
          <i class="bi bi-speedometer2"></i> Panel
        </a>

        <% } %>
        <% if (isLoggedIn) { %>
        <span class="text-white d-none d-lg-block me-2">
                        <%= isAdmin ? "<span class='badge bg-warning text-dark'>ADMIN</span>" : "" %>
                        Hola, <strong><%= nombreUsuario %></strong>
                    </span>
        <a href="<%= request.getContextPath() %>/mis-pedidos" class="btn btn-light btn-sm text-primary fw-bold shadow-sm me-1" title="Mis Compras">
          <i class="bi bi-clock-history"></i>
        </a>
        <a href="<%= request.getContextPath() %>/carro.jsp" class="btn btn-warning position-relative shadow-sm" title="Ver Carrito">
          <i class="bi bi-cart-fill"></i>
        </a>

        <a href="<%= request.getContextPath() %>/logout" class="btn btn-outline-light btn-sm" title="Cerrar Sesión">
          <i class="bi bi-box-arrow-right"></i>
        </a>
        <% } else { %>
        <a href="<%= request.getContextPath() %>/login.html" class="btn btn-light btn-sm fw-bold text-primary shadow-sm">
          <i class="bi bi-person-circle"></i> Login
        </a>
        <% } %>
      </div>
    </div>
  </div>
</nav>

<div class="container pb-5">

  <% if (mensajeFlash != null) { %>
  <div class="alert alert-success alert-dismissible fade show shadow-sm border-0 mb-4" role="alert">
    <i class="bi bi-check-circle-fill me-2"></i> <strong><%= mensajeFlash %></strong>
    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
  </div>
  <% } %>

  <div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold text-secondary"><i class="bi bi-grid-fill"></i> Catálogo</h2>

    <div class="d-flex gap-2">
      <% if (isAdmin) { %>
      <a href="<%= request.getContextPath() %>/productos-form" class="btn btn-primary shadow-sm">
        <i class="bi bi-plus-lg"></i> Nuevo Producto
      </a>
      <% } %>
    </div>
  </div>

  <div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 row-cols-lg-4 g-4">

    <% for (Producto p : productos) {
      if (isAdmin || p.getCondicion() ==1){
    %>
    <div class="col">
      <div class="card h-100 shadow-sm">

        <div class="position-absolute top-0 end-0 p-2">
          <% if (p.getStock() == 0) { %>
          <span class="badge bg-danger shadow-sm">AGOTADO</span>
          <% } else if (p.getStock() < 10) { %>
          <span class="badge bg-warning text-dark shadow-sm">¡Últimos <%= p.getStock() %>!</span>
          <% } %>
        </div>

        <img src="<%= (p.getImagenUrl() != null && !p.getImagenUrl().isEmpty()) ? p.getImagenUrl() : "https://dummyimage.com/300x300/dee2e6/6c757d.jpg&text=Sin+Imagen" %>"
             class="card-img-top" alt="<%= p.getNombre() %>">

        <div class="card-body d-flex flex-column">
          <small class="text-muted text-uppercase fw-bold mb-1" style="font-size: 0.7rem;">
            <%= (p.getCategoria() != null) ? p.getCategoria().getNombre() : "General" %>
          </small>

          <h5 class="card-title text-truncate" title="<%= p.getNombre() %>"><%= p.getNombre() %></h5>

          <p class="card-text small text-secondary flex-grow-1" style="display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden;">
            <%= p.getDescripcion() %>
          </p>

          <% if (isAdmin) { %>
          <small class="text-muted d-block mb-2"><i class="bi bi-barcode"></i> <%= p.getCodigoSKU() != null ? p.getCodigoSKU() : "S/C" %></small>
          <% } %>
          <div class="mb-2">
            <small class="text-muted fw-bold">Disponible:</small>
            <span class="badge <%= (p.getStock() < 5) ? "bg-danger" : "bg-success" %>">
        <%= p.getStock() %> unidades
          </div>
          <div class="mt-auto border-top pt-3">
            <div class="d-flex justify-content-between align-items-end mb-3">
              <span class="text-muted small">Precio:</span>
              <span class="fs-4 fw-bold text-primary">$<%= String.format("%.2f", p.getPrecioVenta()) %></span>
            </div>

            <% if (isAdmin) { %>
            <div class="d-flex gap-2">
              <a href="<%= request.getContextPath() %>/productos-form?id=<%= p.getIdProducto() %>"
                 class="btn btn-outline-warning btn-sm w-50 fw-bold">
                <i class="bi bi-pencil"></i> Editar
              </a>
              <% if (p.getCondicion() == 1) { %>
              <a href="<%= request.getContextPath() %>/productos/cambiar-estado?id=<%= p.getIdProducto() %>&accion=desactivar"
                 class="btn btn-outline-secondary btn-sm flex-fill"
                 title="Desactivar (Ocultar del catálogo)">
                <i class="bi bi-eye-slash"></i>
              </a>
              <% } else { %>

              <a href="<%= request.getContextPath() %>/productos/cambiar-estado?id=<%= p.getIdProducto() %>&accion=activar"
                 class="btn btn-outline-success btn-sm w-50 fw-bold"
                 title="Reactivar">
                <i class="bi bi-eye"></i>
              </a>

              <% } %>
              <a href="<%= request.getContextPath() %>/productos/eliminar?id=<%= p.getIdProducto() %>"
                 class="btn btn-outline-danger btn-sm w-50 fw-bold"
                 onclick="return confirm('¿Estás seguro de eliminar este producto?')">
                <i class="bi bi-trash"></i>
              </a>
            </div>
            <% if (p.getCondicion() == 0) { %>
            <div class="text-center mt-1">
              <span class="badge bg-secondary text-white w-100" style="font-size: 0.7rem;">INACTIVO (No visible al público)</span>
            </div>
            <% } %>
            <% } else { %>
            <% if (isLoggedIn) { %>
            <% if (p.getStock() > 0) { %>
            <a href="<%= request.getContextPath() %>/agregar-carro?id=<%= p.getIdProducto() %>"
               class="btn btn-primary w-100 fw-bold shadow-sm">
              <i class="bi bi-cart-plus"></i> Agregar
            </a>
            <% } else { %>
            <button class="btn btn-secondary w-100" disabled>Sin Stock</button>
            <% } %>
            <% } else { %>
            <a href="<%= request.getContextPath() %>/login.html" class="btn btn-outline-secondary w-100 btn-sm">
              Ingresa para comprar
            </a>
            <% } %>
            <% } %>
          </div>
        </div>
      </div>
    </div>
    <% }} %>

  </div>

  <% if (productos.isEmpty()) { %>
  <div class="text-center py-5 mt-4">
    <div class="mb-3 text-muted"><i class="bi bi-search display-1"></i></div>
    <h3 class="fw-bold text-secondary">No encontramos productos</h3>
    <p class="text-muted">Intenta buscar con otro nombre.</p>
    <a href="<%= request.getContextPath() %>/productos" class="btn btn-outline-primary rounded-pill px-4">Ver todo</a>
  </div>
  <% } %>

</div>

<footer class="bg-dark text-white text-center py-4 mt-5">
  <div class="container">
    <p class="mb-0">&copy; 2025 Papelería "El Estudiante"</p>
  </div>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>