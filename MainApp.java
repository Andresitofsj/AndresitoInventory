package com.andresito.inventory;

import java.sql.Connection;

public class MainApp {

    public static void main(String[] args) {

        // Probar la conexión a MySQL
        Connection conn = ConexionBD.conectar();

        if (conn != null) {
            System.out.println("Sistema conectado a la base de datos correctamente");
        }

        // Probar transacciones
        Compra compra = new Compra(1, 3, 55000);
        compra.procesarCompra();

        Venta venta = new Venta(2, 1, 120000);
        venta.procesarVenta();
    }
}