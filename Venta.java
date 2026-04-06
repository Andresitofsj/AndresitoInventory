package com.andresito.inventory;

public class Venta extends Transaccion {

    public Venta(int productoId, int cantidad, double precio) {
        super(productoId, cantidad, precio);
    }

    public void procesarVenta() {
        System.out.println("Venta realizada. Total: " + calcularTotal());
    }
}