package com.david.web.app.manejodesesiones.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    //declaramos e inicializamos tres variables.
    //privadas para la conexion.
    private static String url="jdbc:mysql://localhost:3306/siscompraventa?useTimeZone=true&serverTimezone=UTC";
    private static String userName="root";
    private static String password="";

    //implementamos un metodo de tipo connection para obtener la conexion mediante las vartiables que inicializamos.
    public static Connection getConnection()throws SQLException {
        return DriverManager.getConnection(url,userName,password);
    }

    public static void main(String[] args) {
        Connection con=null;
        try {
            // Intenta obtener la conexión
            con = getConnection();

            if (con != null) {
                System.out.println("Conexion establecida");
                con.close(); // Cierra la conexión si fue exitosa
                System.out.println("Cerrando conexion...");
            } else {
                // Este 'else' *nunca* se ejecutará si getConnection() lanza la excepción,
                // pero es buena práctica si getConnection() devolviera null sin lanzar.
                System.out.println("Conexion fallida: Retornó null.");
            }

        } catch (SQLException e) {
            // ¡Captura la excepción aquí!
            System.out.println("Conexion fallida!");
            System.err.println("Error: " + e.getMessage()); // Muestra el mensaje de error
            // Opcional: e.printStackTrace(); para ver la traza completa
        }
    }
}
