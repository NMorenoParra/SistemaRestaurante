
package com.mycompany.sistemarestaurante.model;
import java.util.ArrayList;

public class Plato {
    //Atributos
    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private String categoria;
    private ArrayList<IngredientePlato> ingredientes;
    
    //Constructor vacio
    public Plato() {
        this.precio = 0.00;
        this.ingredientes = new ArrayList<>();
    }
    
    //Método constructor
    public Plato(int id, String nombre, String descripcion, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = 0.00;
        this.categoria = categoria;
        this.ingredientes = new ArrayList<>();
    }

    public Plato(int id, String nombre, String descripcion, double precio, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.categoria = categoria;
    }

    public Plato(int id, String nombre, String descripcion, double precio, String categoria, ArrayList<IngredientePlato> ingredientes) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.categoria = categoria;
        this.ingredientes = ingredientes;
    }
    
    
    
 
    //Getters

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public ArrayList<IngredientePlato> getIngredientes() {
        return ingredientes;
    }
    
    
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }
    
    //Setters
    
    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        }
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setIngredientes(ArrayList<IngredientePlato> ingredientes) {
        this.ingredientes = ingredientes;
    }
    
    
    //Método agregar ingredients
    public void agregarIngrediente(IngredientePlato ingrediente){
        ingredientes.add(ingrediente);
    }
    
    //Método calcular precio
    public double calcularPrecio(){
        double total = 0.0;
        for(IngredientePlato i: ingredientes){
            total += i.getCantidad()*i.getProducto().getPrecioUnitario();
        }
        this.precio = total;
        return total;
    }
    
    //Método calcular precioVenta
    public double calcularPrecioVenta(){
        return this.precio*1.5;
    }
    
    //Método mostrarDatos
    @Override
    public String toString() {
        String datos = nombre;
        
        return datos;
    }    
}