
package com.mycompany.sistemarestaurante.model;

import java.time.LocalDate;

public class Cocinero extends Usuario{
    private String especialidad;
    
    //Constructor vacio

    public Cocinero() {
        super();
    }
    
    
    
    //Método constructor
    public Cocinero(String especialidad, int documento, String nombreCompleto, String rol, String correo, String clave, String celular) {
        super(documento, nombreCompleto, rol, correo, clave, celular);
        this.especialidad = especialidad;
    }

    public Cocinero(String especialidad, int id, int documento, String nombreCompleto, String rol, String correo, String celular) {
        super(id, documento, nombreCompleto, rol, correo, celular);
        this.especialidad = especialidad;
    }
    
    
    
    public Cocinero(String especialidad,int id, int documento, String nombreCompleto, String rol, String correo, String clave, String celular) {
        super(id,documento, nombreCompleto, rol, correo, clave, celular);
        this.especialidad = especialidad;
    }

    public Cocinero(String especialidad, int id, int documento, String nombreCompleto, String rol, String correo, String clave, String celular, LocalDate fechaRegistro) {
        super(id, documento, nombreCompleto, rol, correo, clave, celular, fechaRegistro);
        this.especialidad = especialidad;
    }
    
    
    
    
    // Getter y Setter
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    //Método toString
    @Override
    public String toString() {
        return super.toString() + "Especialidad: " + especialidad + "\n";
    }
    
}
