package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.Usuario;
import com.david.web.app.sistemapapeleria.repositorio.UsuarioRepositoryJdbcImpl;
import com.david.web.app.sistemapapeleria.util.HashUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Recibir datos del formulario
        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String username = req.getParameter("username");
        String passwordRaw = req.getParameter("password");

        // 2. Obtener la conexión viva del Filtro
        Connection conn = (Connection) req.getAttribute("conn");

        try {
            // 3. Encriptar la contraseña (SEGURIDAD PROFESIONAL)
            // Nunca guardamos texto plano. Usamos SHA-256.
            String passwordHash = HashUtil.encriptar(passwordRaw);

            // 4. Crear el objeto Usuario
            Usuario u = new Usuario();
            u.setNombre(nombre);
            u.setApellido(apellido);
            u.setUsername(username);
            u.setPassword(passwordHash); // Guardamos el Hash cifrado

            // 5. Guardar en Base de Datos
            UsuarioRepositoryJdbcImpl repo = new UsuarioRepositoryJdbcImpl(conn);
            repo.guardar(u);

            // 6. Éxito: Redirigir al Login
            // (Opcional: Podrías pasar un mensaje flash aquí si quisieras)
            resp.sendRedirect(req.getContextPath() + "/login.jsp");

        } catch (SQLException e) {
            e.printStackTrace();
            // 7. Manejo de Errores (Ej: Usuario duplicado)
            // Si falla, no explotamos. Devolvemos al usuario al registro con el mensaje.
            String mensajeError = "Error al registrar: " + e.getMessage();
            if (e.getMessage().contains("Duplicate entry")) {
                mensajeError = "El nombre de usuario '" + username + "' ya existe. Intenta con otro.";
            }

            req.setAttribute("error", mensajeError);
            // Mantenemos los datos para que no tenga que escribir todo de nuevo (menos la clave)
            req.setAttribute("nombre", nombre);
            req.setAttribute("apellido", apellido);
            req.setAttribute("username", username);

            getServletContext().getRequestDispatcher("/registro.jsp").forward(req, resp);
        }
    }
}