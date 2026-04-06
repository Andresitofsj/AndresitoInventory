package com.andresito.inventory;

import java.util.HashMap;
import java.util.Map;

public class CacheProduct {
    // Guardamos ID de producto y su precio unitario
    private static Map<Integer, Double> productosCache = new HashMap<>();

    public static void cargarCache() {
        // Simulamos datos que vienen de la tabla 'Productos'
        productosCache.put(1, 55000.0); // Producto A
        productosCache.put(2, 120000.0); // Producto B
        productosCache.put(3, 8500.0);   // Producto C
        System.out.println("⚡ [Caché] Precios de productos optimizados.");
    }

    public static double obtenerPrecio(int id) {
        return productosCache.getOrDefault(id, 0.0);
    }
}