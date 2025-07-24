
package com.mycompany.sistemarestaurante.model;

public class IngredientePlato {
    //Atributos
    private int id;
    private Producto producto;
    private Plato plato;
    private double cantidad;
    
    //Constructor vacio
    public IngredientePlato() {
    }
    
    //Método constructor
    public IngredientePlato(int id, Producto producto, Plato plato, double cantidad) {
        this.id = id;
        this.producto = producto;
        this.plato = plato;
        this.cantidad = cantidad;
    }

    public IngredientePlato(Producto producto, double cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }
    
    
    
    //Getters
    public Producto getProducto() {
        return producto;
    }

    public double getCantidad() {
        return cantidad;
    }

    public int getId() {
        return id;
    }

    public Plato getPlato() {
        return plato;
    }
    
    //setters

    public void setId(int id) {
        this.id = id;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public void setPlato(Plato plato) {
        this.plato = plato;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
    
    
    
}
