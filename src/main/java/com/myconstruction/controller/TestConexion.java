package com.myconstruction.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConexion {
    public static void main(String[] args) {
        String jdbcURL = "jdbc:mysql://localhost:3306/myconstruction?useSSL=false&serverTimezone=UTC";
        String jdbcUsername = "root";
        String jdbcPassword = ""; // en XAMPP suele ser vacío

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword)) {
                System.out.println("✅ Conexión exitosa a MySQL con XAMPP");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("❌ No se encontró el driver JDBC de MySQL. Revisa el pom.xml y actualiza Maven.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar a MySQL. Revisa URL/usuario/clave y que MySQL esté iniciado en XAMPP.");
            e.printStackTrace();
        }
    }
}
