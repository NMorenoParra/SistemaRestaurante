package com.mycompany.sistemarestaurante.model;


public class Producto {
    //Atributos
    private int id;
    private String nombre;
    private double stock;
    private double precioUnitario;
    
    //Constructor  vacio
    public Producto() {
    }
    
    //Método constructor
    public Producto(int id, String nombre,double stock, double precioUnitario) {
        this.id = id;
        this.nombre = nombre;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
    }
    
    public Producto(String nombre,double stock, double precioUnitario) {
        this.nombre = nombre;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
    }
    
    //Getters
    
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getStock() {
        return stock;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setStock(double stock) {
        this.stock = stock;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
    
    
    
    //Métodos de gestion stock
    
    public void agregarStock(double cantidad,double costoTotal){
        this.stock += cantidad; 
        
        Contabilidad.getInstance().registrarEgreso("Compra de " + nombre + " (" + cantidad  + ")", costoTotal);
    }
    
    public void reducirStock(double cantidad){
        this.stock -= cantidad;
    }
    
    //Método para ver datos
    @Override
    public String toString(){
        String data = "Id: " + id + "\n"
                    + "Nombre: " + nombre + "\n"
                    + "Stock: " + stock + "\n"
                    + "Precio Unitario: " + precioUnitario + "\n";
        
        return data;
    }
}
