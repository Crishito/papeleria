<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.david.web.app.sistemapapeleria.models.Producto" %>
<%@ page import="com.david.web.app.sistemapapeleria.models.Categoria" %>

<%
  // 1. RECUPERAMOS EL PRODUCTO (Para llenar los campos si es edición)
  Producto p = (Producto) request.getAttribute("producto");

  // 2. RECUPERAMOS LA LISTA DE CATEGORÍAS (Para el Select)
  List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");

  // Título dinámico
  String titulo = (p.getIdProducto() > 0) ? "Editar Producto" : "Nuevo Producto";
%>

<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title><%= titulo %> | Administración</title>

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

  <style>
    body { font-family: 'Poppins', sans-serif; background-color: #f8f9fa; }
    .form-card { border: none; border-radius: 15px; box-shadow: 0 10px 30px rgba(0,0,0,0.05); }
    .form-header { background-color: #0d6efd; color: white; border-radius: 15px 15px 0 0; padding: 20px; }
  </style>
</head>
<body>

<div class="container mt-5 mb-5">
  <div class="row justify-content-center">
    <div class="col-lg-8">

      <div class="card form-card">

        <div class="form-header d-flex justify-content-between align-items-center">
          <h4 class="mb-0 fw-bold"><i class="bi bi-box-seam"></i> <%= titulo %></h4>
          <a href="<%= request.getContextPath() %>/productos" class="btn btn-sm btn-light text-primary fw-bold">
            <i class="bi bi-x-lg"></i> Cancelar
          </a>
        </div>

        <div class="card-body p-4">

          <form action="<%= request.getContextPath() %>/productos-form" method="post">

            <input type="hidden" name="id" value="<%= p.getIdProducto() %>">

            <div class="row g-3">

              <div class="col-md-6">
                <label class="form-label fw-bold text-secondary">Nombre del Producto</label>
                <input type="text" name="nombre" class="form-control"
                       value="<%= p.getNombre() != null ? p.getNombre() : "" %>"
                       placeholder="Ej: Cuaderno Universitario" required autofocus>
              </div>

              <div class="col-md-6">
                <label class="form-label fw-bold text-secondary">Código SKU</label>
                <input type="text" name="sku" id="sku" class="form-control"
                       value="<%= p.getCodigoSKU() != null ? p.getCodigoSKU() : "" %>"
                       placeholder="Ej: CUA-001" required>
              </div>

              <div class="col-md-4">
                <label class="form-label fw-bold text-secondary">Precio ($)</label>
                <div class="input-group">
                  <span class="input-group-text">$</span>
                  <input type="number" step="0.01" name="precio" class="form-control"
                         value="<%= p.getPrecioVenta() != null ? p.getPrecioVenta() : "" %>" required>
                </div>
              </div>

              <div class="col-md-4">
                <label class="form-label fw-bold text-secondary">Stock (Unidades)</label>
                <input type="number" name="stock" class="form-control"
                       value="<%= p.getStock() %>" required>
              </div>

              <div class="col-md-4">
                <label class="form-label fw-bold text-secondary">Categoría</label>
                <div class="input-group">
                  <select name="categoria" class="form-select" required>
                    <option value="">-- Selecciona --</option>
                    <% if (categorias != null) { %>
                    <% for(Categoria c : categorias) { %>
                    <option value="<%= c.getIdCategoria() %>"
                            <%= (p.getCategoria() != null && p.getCategoria().getIdCategoria() == c.getIdCategoria()) ? "selected" : "" %>>
                      <%= c.getNombre() %>
                    </option>
                    <% } %>
                    <% } %>
                  </select>
                  <button class="btn btn-outline-secondary" type="button" data-bs-toggle="modal" data-bs-target="#modalCategoria" title="Nueva Categoría">
                    <i class="bi bi-plus-lg"></i>
                  </button>
                </div>
              </div>

              <div class="col-12">
                <label class="form-label fw-bold text-secondary">URL de la Imagen</label>
                <input type="url" name="imagen" class="form-control"
                       value="<%= p.getImagenUrl() != null ? p.getImagenUrl() : "" %>"
                       placeholder="https://ejemplo.com/imagen.jpg">
                <div class="form-text">Copia y pega el enlace de una imagen de internet.</div>
              </div>

              <div class="col-12">
                <label class="form-label fw-bold text-secondary">Descripción</label>
                <textarea name="descripcion" class="form-control" rows="3" placeholder="Detalles del producto..."><%= p.getDescripcion() != null ? p.getDescripcion() : "" %></textarea>
              </div>

              <div class="col-12 text-end mt-4">
                <a href="<%= request.getContextPath() %>/productos" class="btn btn-outline-secondary me-2">Cancelar</a>
                <button type="submit" class="btn btn-primary px-4 fw-bold">
                  <i class="bi bi-save"></i> Guardar Producto
                </button>
              </div>

            </div>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>

<div class="modal fade" id="modalCategoria" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered">
    <div class="modal-content border-0 shadow">
      <div class="modal-header bg-primary text-white">
        <h5 class="modal-title"><i class="bi bi-tag-fill"></i> Nueva Categoría</h5>
        <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>

      <form action="<%= request.getContextPath() %>/categorias/crear-rapido" method="post">
        <div class="modal-body p-4">
          <div class="mb-3">
            <label class="form-label fw-bold">Nombre de la Categoría</label>
            <input type="text" name="catNombre" class="form-control form-control-lg" placeholder="Ej: Mochilas" required>
          </div>
          <p class="text-muted small mb-0">La categoría se creará inmediatamente y podrás usarla al volver a cargar el formulario.</p>
        </div>
        <div class="modal-footer bg-light">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
          <button type="submit" class="btn btn-primary fw-bold">Guardar Categoría</button>
        </div>
      </form>
    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>