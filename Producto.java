package org.example;

public class Producto {

    private String nombre;
    private String categoria;
    private double precio;
    private int stock;

    public Producto() {
    }

    public Producto(String nombre, double precio, String categoria, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }
    public String toString(){
        return "productos{ nombre="+nombre+" categoria="+categoria+" precio="+precio+" stock="+stock+" }";
    }
}
