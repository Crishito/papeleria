package com.david.web.app.manejodesesiones.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.david.web.app.manejodesesiones.services.LoginService;
import com.david.web.app.manejodesesiones.services.LoginServiceImpl;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Cookie;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

@WebServlet({"/login","/login.html"})
public class LoginServlet extends HttpServlet {
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LoginService auth = new LoginServiceImpl();
        Optional<String> usernameOptional = auth.getUsername(req);
        resp.setContentType("text/html;charset=UTF-8");
        if(usernameOptional.isPresent()) {
            //COntador de la cookie - leo
            String contadorStr = "0"; //valor por defecto de la cookie
            //leo la cookie, y en el caso que no exista la crea.
            Cookie[] cookies = req.getCookies() != null ? req.getCookies() : new Cookie[0];
            for(Cookie c: cookies) {
                if(c.getName().equals("contadorVisitas")){
                    contadorStr = c.getValue();
                    break;
                }
            }

            try(PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html lang=\"es\">"); // Añadí el idioma
                out.println("<head>");
                out.println("<meta charset=\"UTF-8\">");
                // Añadido para que Bootstrap funcione bien en móviles
                out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
                out.println("<title>Hola " + usernameOptional.get() + "</title>");

                // --- INICIO: BOOTSTRAP CSS ---
                out.println("<link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css\" rel=\"stylesheet\" integrity=\"sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH\" crossorigin=\"anonymous\">");
                // --- FIN: BOOTSTRAP CSS ---

                out.println("</head>");
                out.println("<body>");

                //  CONTENIDO CON BOOTSTRAP
                out.println("<div class=\"container mt-5\">"); // Contenedor principal con margen superior

                // Un saludo  usando una "alerta" de Bootstrap
                out.println("<div class=\"alert alert-success\" role=\"alert\">");
                out.println("<h1 class=\"alert-heading\">Hola " + usernameOptional.get() + "!</h1>");
                // Corregí el espacio que faltaba entre la variable y "veces"
                out.println("<p>Has iniciado sesión <strong>" + contadorStr + "</strong> veces.</p>");
                out.println("</div>");

                out.println("<hr>"); // Una línea divisoria

                // Estilizando los enlaces como botones
                out.println("<p>");
                // Usamos req.getContextPath() para que los enlaces siempre funcionen
                out.println("<a href=\"" + req.getContextPath() + "/index.html\" class=\"btn btn-primary\">Ir a Home</a>");
                out.println("<a href=\"" + req.getContextPath() + "/logout\" class=\"btn btn-danger ms-2\">Cerrar Sesión</a>"); // ms-2 = margen izquierdo
                out.println("</p>");

                out.println("</div>"); // Cierre del .container

                out.println("<script src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js\" integrity=\"sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz\" crossorigin=\"anonymous\"></script>");


                out.println("</body>");
                out.println("</html>");

            }

        }else{
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);

        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            //CONTADOR!!
            int contador=0;
            //leo la cookie que viene de la peticion
            Cookie[] cookies = req.getCookies() != null ? req.getCookies() : new Cookie[0];
            //busco si ya existe la cookie "Contador visita"
            for(Cookie c: cookies) {
                if(c.getName().equals("contadorVisitas")){
                    try{
                        //si existe obtengo su valor y lo convierto a INT
                        contador = Integer.parseInt(c.getValue());
                    } catch (NumberFormatException e) {
                        //si el valor no es un numero, lo reinicio.
                        contador=0;
                    }
                }
            }
            //incremento el contador en 1
            contador++;

            //se crea la cookie o se sobreescribe si ya existe
            Cookie contadorCookie = new Cookie("contadorVisitas", String.valueOf(contador));
            // agergo un tiempo de vida a la cookie - AUNQUE NO SE SOLICITO
            contadorCookie.setMaxAge(3600);
            //agrego la cookie a la respuesta quye se enviara al navegador
            resp.addCookie(contadorCookie);

            //creo la sesion
            HttpSession session = req.getSession();
            //guardo los datos de la session. el atributo username
            session.setAttribute("username", username);
            //redirijo a login.
            resp.sendRedirect(req.getContextPath() + "/login");
        }else{
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED,"MI BRO CREDENCIALES INCORRECTOS.");
        }

    }
}
