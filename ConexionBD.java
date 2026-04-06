package com.andresito.inventory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement; // IMPORTANTE: Agregamos esto
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/andresitoinventorydb";
    private static final String USER = "root";
    private static final String PASSWORD = "3693";

    public static Connection conectar() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            // System.out.println("Conexion exitosa a MySQL")
            return conn;
        } catch (SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
            return null;
        }
    }

    // Metodo aprendido para registrar la venta que llega del Consumidor
    
    public static void registrarVenta(int idProducto, int idCliente, int cantidad, double total) {
        String sql = "INSERT INTO ventas (id_producto, id_cliente, cantidad, total) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = conectar(); 
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            if (conn == null) return;

            pst.setInt(1, idProducto);
            pst.setInt(2, idCliente);
            pst.setInt(3, cantidad);
            pst.setDouble(4, total);

            pst.executeUpdate();
            System.out.println("✅ Venta registrada en MySQL desde el Mensaje de ActiveMQ");

        } catch (SQLException e) {
            System.out.println("❌ Error al insertar venta: " + e.getMessage());
        }
    }
}
