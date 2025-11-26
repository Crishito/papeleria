<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  // Lógica de Sesión para mostrar u ocultar botones
  String nombreUsuario = (String) session.getAttribute("nombre");
  if (nombreUsuario == null) {
    nombreUsuario = (String) session.getAttribute("username");
  }

  boolean isLogged = (session.getAttribute("username") != null);
  String rol = (String) session.getAttribute("rol");
  boolean isAdmin = "admin".equals(rol);
%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Papelería El Estudiante - Inicio</title>

  <link rel="icon" href="https://cdn-icons-png.flaticon.com/512/167/167707.png" type="image/png">

  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;700&display=swap" rel="stylesheet">

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

  <style>
    /* Aplicar la fuente a todo el sitio */
    body {
      font-family: 'Poppins', sans-serif;
      background-color: #f8f9fa;
    }

    /* Estilo Hero (Banner Principal) */
    .hero-section {
      background: linear-gradient(135deg, #0d6efd 0%, #0dcaf0 100%);
      color: white;
      padding: 5rem 2rem;
      border-radius: 0 0 50px 50px; /* Curva suave abajo */
      margin-bottom: 4rem;
      box-shadow: 0 4px 15px rgba(13, 110, 253, 0.2);
    }

    /* Iconos de las tarjetas */
    .feature-icon {
      font-size: 3rem;
      margin-bottom: 1rem;
      transition: transform 0.3s;
    }

    /* Efecto Hover en Tarjetas */
    .card-hover {
      border: none;
      border-radius: 15px;
      transition: all 0.3s ease;
    }
    .card-hover:hover {
      transform: translateY(-10px);
      box-shadow: 0 15px 30px rgba(0,0,0,0.1) !important;
    }
    .card-hover:hover .feature-icon {
      transform: scale(1.2);
    }
  </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm sticky-top">
  <div class="container">
    <a class="navbar-brand fw-bold text-primary" href="#">
      <i class="bi bi-pencil-square"></i> El Estudiante
    </a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
      <span class="navbar-toggler-icon"></span>
    </button>

    <div class="collapse navbar-collapse justify-content-end" id="navbarNav">
      <ul class="navbar-nav gap-2 align-items-center">
        <li class="nav-item">
          <a class="nav-link active fw-bold" href="#">Inicio</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="<%= request.getContextPath() %>/productos">Catálogo</a>
        </li>
        <% if (isAdmin) { %>  <a href="<%= request.getContextPath() %>/admin/dashboard" class="btn btn-dark btn-sm shadow-sm me-2">
        <i class="bi bi-speedometer2"></i> Panel
      </a>
        <% } %>

        <% if (isAdmin) { %>
        <a href="<%= request.getContextPath() %>/admin/dashboard" class="btn btn-dark btn-sm shadow-sm me-2">
          <i class="bi bi-speedometer2"></i> Panel
        </a>
        <a href="<%= request.getContextPath() %>/mis-pedidos" class="btn btn-light btn-sm text-primary fw-bold shadow-sm me-1" title="Mis Compras">
          <i class="bi bi-clock-history"></i>
        </a>

        <% } %>
        <% if (isLogged) { %>
        <li class="nav-item ms-2">
          <a class="btn btn-warning btn-sm text-white fw-bold shadow-sm" href="<%= request.getContextPath() %>/carro.jsp">
            <i class="bi bi-cart-fill"></i> Carrito
          </a>
        </li>
        <li class="nav-item">
          <a class="btn btn-outline-danger btn-sm" href="<%= request.getContextPath() %>/logout">
            <i class="bi bi-box-arrow-right"></i>
          </a>
        </li>
        <% } else { %>
        <li class="nav-item ms-2">
          <a class="btn btn-primary btn-sm fw-bold px-3 shadow-sm" href="<%= request.getContextPath() %>/login.html">
            Iniciar Sesión
          </a>
        </li>
        <% } %>
      </ul>
    </div>
  </div>
</nav>

<header class="hero-section text-center animate__animated animate__fadeIn">
  <div class="container">
    <h1 class="display-4 fw-bold mb-3">Todo para tus clases en un solo lugar</h1>
    <p class="lead mb-4 opacity-75">Encuentra cuadernos, arte, escritura y oficina con los mejores precios del mercado.</p>

    <div class="d-flex justify-content-center gap-3">
      <a href="<%= request.getContextPath() %>/productos" class="btn btn-light btn-lg fw-bold text-primary px-5 shadow">
        <i class="bi bi-shop"></i> Ver Catálogo Completo
      </a>
    </div>
  </div>
</header>

<div class="container mb-5">
  <div class="row text-center mb-5">
    <div class="col">
      <h2 class="fw-bold text-secondary">Nuestras Categorías</h2>
      <p class="text-muted">Haz clic para ver los productos</p>
    </div>
  </div>

  <div class="row g-4">
    <div class="col-md-4">
      <div class="card h-100 shadow-sm card-hover p-4">
        <div class="card-body">
          <i class="bi bi-journal-bookmark-fill feature-icon text-primary"></i>
          <h4 class="card-title fw-bold mt-3">Escolar</h4>
          <p class="card-text text-muted">Cuadernos, carpetas y todo lo necesario para el regreso a clases.</p>
          <a href="<%= request.getContextPath() %>/productos?q=cuaderno" class="btn btn-outline-primary rounded-pill mt-2">Ver Escolar &rarr;</a>
        </div>
      </div>
    </div>

    <div class="col-md-4">
      <div class="card h-100 shadow-sm card-hover p-4">
        <div class="card-body">
          <i class="bi bi-pen-fill feature-icon text-warning"></i>
          <h4 class="card-title fw-bold mt-3">Escritura</h4>
          <p class="card-text text-muted">Bolígrafos, lápices, marcadores y correctores de todas las marcas.</p>
          <a href="<%= request.getContextPath() %>/productos?q=esfero" class="btn btn-outline-warning text-dark rounded-pill mt-2">Ver Escritura &rarr;</a>
        </div>
      </div>
    </div>

    <div class="col-md-4">
      <div class="card h-100 shadow-sm card-hover p-4">
        <div class="card-body">
          <i class="bi bi-palette-fill feature-icon text-success"></i>
          <h4 class="card-title fw-bold mt-3">Arte y Diseño</h4>
          <p class="card-text text-muted">Pinturas, pinceles, lienzos y materiales para tus proyectos creativos.</p>
          <a href="<%= request.getContextPath() %>/productos?q=arte" class="btn btn-outline-success rounded-pill mt-2">Ver Arte &rarr;</a>
        </div>
      </div>
    </div>
  </div>
</div>

<footer class="bg-dark text-white pt-5 pb-3 mt-5">
  <div class="container">
    <div class="row">
      <div class="col-md-5 mb-4">
        <h5 class="fw-bold text-warning"><i class="bi bi-pencil-square"></i> El Estudiante</h5>
        <p class="small text-secondary mt-3">
          Tu aliado en educación desde 2025. Ofrecemos calidad, variedad y buenos precios para estudiantes y oficinas.
          Hacemos envíos a todo el país.
        </p>
      </div>
      <div class="col-md-3 mb-4">
        <h6 class="fw-bold mb-3">Enlaces Rápidos</h6>
        <ul class="list-unstyled small">
          <li class="mb-2"><a href="<%= request.getContextPath() %>/productos" class="text-decoration-none text-secondary hover-white">Catálogo</a></li>
          <li class="mb-2"><a href="<%= request.getContextPath() %>/login.html" class="text-decoration-none text-secondary hover-white">Iniciar Sesión</a></li>
          <li class="mb-2"><a href="<%= request.getContextPath() %>/carro.jsp" class="text-decoration-none text-secondary hover-white">Carrito de Compras</a></li>
        </ul>
      </div>
      <div class="col-md-4 mb-4">
        <h6 class="fw-bold mb-3">Contacto</h6>
        <p class="small text-secondary">
          <i class="bi bi-geo-alt-fill me-2"></i> Sangolqui, calle cayambe y guayabos 542<br>
          <i class="bi bi-envelope-fill me-2"></i> cd.santander@itq.edu.ec<br>
          <i class="bi bi-whatsapp me-2"></i> +593 983423590
        </p>
      </div>
    </div>
    <hr class="border-secondary">
    <div class="text-center small text-secondary">
      &copy; 2025 Sistema de Gestión de Papelería. Proyecto Final.
    </div>
  </div>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>