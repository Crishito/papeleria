package com.david.web.app.manejodesesiones.filter;

import com.david.web.app.manejodesesiones.services.ServiceJdbcException;
import com.david.web.app.manejodesesiones.util.Conexion;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;


@WebFilter("/*")
public class ConexionFilter implements Filter {
    //una calse filter en java es un objeto que realiza tareas de filtrado.
    // en las solicitudes de peticion y respuesta a un recurso.
    // los filtros se pueden ejecutar de manera dinamica, para transformar la informacion.
    // que contiene -

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        //request - peticion del cliente
        // response - respuesta del servidor.
        //filter CHAIN - es una clase de filtro que representa el flujo de procesamiento
        //llama al metodo chain.dofilter(request, response) dentro de un filtro
        //para la solicitud al siguiente filtro o al recurso destino (servlet, jsp, pdf u otro)

        // LLAMAR A LA CONEXION
        try (Connection connection = Conexion.getConnection()){
            //verificamos que la conexion no se realice automaticamente.
            if (connection.getAutoCommit()) {
                //cambiamos a una conexion manual.
                connection.setAutoCommit(false);
            }
            try{
                request.setAttribute("conn", connection);
                chain.doFilter(request, response);
                connection.commit();
            }catch(SQLException |ServiceJdbcException e){
                connection.rollback();
                ((HttpServletResponse) response).sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
                e.printStackTrace();
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
