package com.mycompany.sistemarestaurante.model;

public class Mesa {
    // Atributos
    private int id;
    private int capacidad;
    private String estado;
    
    //constructor vacio
    public Mesa() {}
    
    // Método constructor
    public Mesa(int capacidad) {
        this.capacidad = capacidad;
        this.estado = "Disponible";
    }
    
    public Mesa(int id,int capacidad) {
        this.id = id;
        this.capacidad = capacidad;
        this.estado = "Disponible";
    }
    
    //Getters

    public int getId() {
        return id;
    }
    

    public int getCapacidad() {
        return capacidad;
    }

    public String getEstado() {
        return estado;
    }
    
    //Setters
    
    public void setEstado(String estado) {      
        String estadoEnMinuscula = estado.toLowerCase();
        
        if("disponible".equals(estadoEnMinuscula) || "ocupada".equals(estadoEnMinuscula)){
            this.estado = estadoEnMinuscula;
        }
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    
    
    //Método esDisponible
    public boolean esDisponible() {
        return "disponible".equals(this.estado);
    }
    
    // Método mostrarInfo
    @Override
    public  String toString() {
        String info = String.valueOf(id);
        
        return info;
    }
    
}
