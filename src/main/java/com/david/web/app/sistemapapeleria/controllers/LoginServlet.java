package com.david.web.app.sistemapapeleria.controllers;

import com.david.web.app.sistemapapeleria.models.Usuario;
import com.david.web.app.sistemapapeleria.repositorio.UsuarioRepositoryJdbcImpl;
import com.david.web.app.sistemapapeleria.services.LoginService;
import com.david.web.app.sistemapapeleria.services.LoginServiceImpl;

import com.david.web.app.sistemapapeleria.util.HashUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

@WebServlet({"/login", "/login.html"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LoginService auth = new LoginServiceImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        if (usernameOptional.isPresent()) {
            // COOKIE - contador de visitas - RECORDATORIO DE ELIMINAR EL CONTADOR SI LO VEO FEO!!!
            String contadorStr = "0";
            Cookie[] cookies = req.getCookies();
            if (cookies != null) {
                for (Cookie c : cookies) {
                    if ("contadorVisitas".equals(c.getName())) {
                        contadorStr = c.getValue();
                        break;
                    }
                }
            }

            // Pasamos el contador al JSP
            req.setAttribute("contadorVisitas", contadorStr);

            // Redirigimos a la bienvenida
            getServletContext().getRequestDispatcher("/bienvenida.jsp").forward(req, resp);

        } else {
            // Si no está logueado, mostramos el formulario de login
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String passwordIngresada = req.getParameter("password");
        String passwordHash = HashUtil.encriptar(passwordIngresada);

        // 1. OBTENGO EL FILTRO
        Connection conn = (Connection) req.getAttribute("conn");

        try {
            // 2. INSTANCIAR REPOSITORIO Y BUSCAR USUARIO
            UsuarioRepositoryJdbcImpl usuarioRepo = new UsuarioRepositoryJdbcImpl(conn);
            Usuario usuarioDb = usuarioRepo.porUsername(username);

            // 3. VALIDAR CREDENCIALES
            if (usuarioDb != null && usuarioDb.getPassword().equals(passwordHash)) {

                // ---  COOKIES (Contador) ---
                int contador = 0;
                Cookie[] cookies = req.getCookies();
                if (cookies != null) {
                    for (Cookie c : cookies) {
                        if ("contadorVisitas".equals(c.getName())) {
                            try {
                                contador = Integer.parseInt(c.getValue());
                            } catch (NumberFormatException e) {
                                contador = 0;
                            }
                            break;
                        }
                    }
                }
                contador++;
                Cookie contadorCookie = new Cookie("contadorVisitas", String.valueOf(contador));
                contadorCookie.setMaxAge(3600 * 24 * 30); // 30 días
                contadorCookie.setPath("/");
                resp.addCookie(contadorCookie);

                //  CREACIÓN DE SESIÓN
                HttpSession session = req.getSession();
                session.setAttribute("username", usuarioDb.getUsername());
                session.setAttribute("rol", usuarioDb.getRol());
                session.setAttribute("nombre", usuarioDb.getNombre());
                resp.sendRedirect(req.getContextPath() + "/login");

            } else {
                // Login fallido
                req.setAttribute("error", "Usuario o contraseña incorrectos.");
                getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
            }

        } catch (SQLException e) {
            throw new ServletException("Error de base de datos", e);
        }
    }
}