package com.andresito.inventory;

import java.util.HashMap;
import java.util.Map;

public class CacheBranch {
    // Diccionario para guardar ID de sucursal y su nombre/ubicación
    private static Map<Integer, String> sucursalesCache = new HashMap<>();

    public static void cargarCache() {
        // Simulamos la carga inicial desde la BD para mejorar rendimiento
        sucursalesCache.put(1, "Sede Central - Bogotá");
        sucursalesCache.put(2, "Sucursal Norte - Medellín");
        sucursalesCache.put(3, "Sucursal Sur - Cali");
        System.out.println("⚡ [Caché] Sucursales cargadas en memoria.");
    }

    public static String obtenerSucursal(int id) {
        return sucursalesCache.getOrDefault(id, "Sucursal no encontrada");
    }
}
