package com.andresito.inventory;

public class Compra extends Transaccion {

    public Compra(int productoId, int cantidad, double precio) {
        super(productoId, cantidad, precio);
    }

    public void procesarCompra() {
        System.out.println("Compra registrada. Total: " + calcularTotal());
    }
}