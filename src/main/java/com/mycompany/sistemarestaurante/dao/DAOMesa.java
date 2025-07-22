package com.mycompany.sistemarestaurante.dao;
import java.sql.*;
import com.mycompany.sistemarestaurante.model.*;
import java.util.*;
import java.time.*;

public class DAOMesa {
    private Connection con;

    public DAOMesa() {
        this.con = ConexionBD.conectar();
    }
    
    //Método de registrar
    public boolean registrar(Mesa m){
        String query = "INSERT INTO Mesa(Capacidad) VALUES (?)";
        
        try{
            if(con != null){           
                if(m.getCapacidad() > 0){
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1, m.getCapacidad());

                    ps.executeUpdate();
                    return true;
                }
                else{
                    System.out.println("Datos invalidos");
                    return false;
                }             
            }
            else{
                System.out.println("Error al conectar con la base de datos");
                return false;
            }
        }
        catch(SQLException e){
            System.out.println("Error al registrar la mesa: " + e.getMessage());
            return false;
        }
    }
    
    //Metodo consultar
    public List<Mesa> consultar(){
        String query = "SELECT*FROM Mesa WHERE EstadoMesa = 1";
        List<Mesa> lista = new ArrayList<>();
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                while(answer.next()){
                    int id = answer.getInt("IdMesa");
                    int capacidad = answer.getInt("Capacidad");
                    
                    Mesa m = new Mesa(id,capacidad);
                    lista.add(m);
                }
                
                return lista;
            }
            else{
                System.out.println("Error al conectar con la base de datos");
                return Collections.emptyList();
            }
        }
        catch(SQLException e){
            System.out.println("Error al consultar las mesas: " + e.getMessage());
            return Collections.emptyList();
        }
    }
    
    //Metodo consultarPorID
    public Mesa consultarPorId(int id){
        String query = "SELECT*FROM Mesa WHERE IdMesa = ?  AND EstadoMesa = 1";
        
        try{
            if(con != null){
               PreparedStatement ps = con.prepareStatement(query);
               ps.setInt(1, id);
               ResultSet answer = ps.executeQuery();
               
               if(answer.next()){
                    int idM = answer.getInt("IdMesa");
                    int capacidad = answer.getInt("Capacidad");   
                    Mesa m = new Mesa(idM,capacidad);
                    
                    return m;
               }
               else{
                   return null;
               }
            }
            else{
                System.out.println("Error al conectarse con la base de datos");
                return null;
            }        
        }
        catch(SQLException e){
            System.out.println("Error al consultar mesa");
            return null;
        }
    }
    
    //Metodo de modificar
    public boolean modificar(Mesa m){
        String query = "CALL ModificarMesa(?,?)";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, m.getId());
                ps.setInt(2, m.getCapacidad());
                
                ps.executeUpdate();
                
                return true;
            }
            else{
                System.out.println("Error al conectar con la base de datos");
                return false;
            }
        }
        catch(SQLException e){
            System.out.println("Error al modificar mesa: " + e.getMessage());
            return false;
        }
    }
    
    //Metodo de modificar estado
    public boolean modificarEstado(int id){
        String query = "UPDATE Mesa SET Estado = ? WHERE IdMesa = ?";
        
        try{
            if(con != null){
                Mesa mesa = consultarPorId(id);
                PreparedStatement ps = con.prepareStatement(query);
                
                ps.setString(1,mesa.getEstado().equals("Disponible") ? "No Disponible" : "Disponible");
                ps.setInt(2, id);
                
                ps.executeUpdate();
                return true;
            }
            else{
                System.out.println("Error al conectar con la base de datos");
                return false;
            }
            
        }
        catch(SQLException e){
            System.out.println("Error al modificar estado de mesa: " + e.getMessage());
            return false;
        }
        
    }
    
    //Metodo Eliminar
    public boolean eliminar(int id){
        String query = "UPDATE Mesa SET EstadoMesa = 2 WHERE IdMesa = ?";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1,id);
                
                ps.executeUpdate();
                return true;
            }
            else{
                System.out.println("Error al conectarse con la base de datos");
                return false;
            }
        }
        catch(SQLException e){
            System.out.println("Error al eliminar la mesa: " + e.getMessage());
            return false;
        }
    }
    
    public int contarMesa(){
        String query = "SELECT COUNT(*) AS TotalRegistros FROM Mesa";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int totalMesas = answer.getInt("TotalRegistros");
                    return totalMesas;
                }
                else{
                    return 0;
                }
            }
            else{
                System.out.println("Error al conectarse con la base de datos");
                return 0;
            }   
        }
        catch(SQLException e){
            System.out.println("Error al contar los productos: " + e.getMessage());
            return 0;
        }
    }
    
}
