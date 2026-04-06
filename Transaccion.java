package com.andresito.inventory;

public class Transaccion {
    protected int productoId;
    protected int cantidad;
    protected double precio;

    public Transaccion(int productoId, int cantidad, double precio) {
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public double calcularTotal() {
        return cantidad * precio;
    }
}