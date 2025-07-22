package com.mycompany.sistemarestaurante.dao;
import java.sql.*;
import com.mycompany.sistemarestaurante.model.*;
import java.util.*;
import java.time.*;

public class DAOProducto {
    private Connection con;

    public DAOProducto() {
        this.con = ConexionBD.conectar();
    }
    
    //registrar
    public boolean registrar(Producto p){
        String query = "INSERT INTO Producto(Nombre,Stock, PrecioUnitario) VALUES(?,?,?)";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1,p.getNombre());
                ps.setDouble(2,p.getStock());
                ps.setDouble(3,p.getPrecioUnitario());
                
                ps.executeUpdate();
                return true;
            }
            else{
                System.out.println("Error al conectar con la base de datos");
                return false;
            }
            
        }
        catch(SQLException e){
            System.out.println("Error al registrar el producto: " + e.getMessage());
            return false;
        }
    }
    
    //consultar
    public List<Producto> consultar(){
        String query = "SELECT*FROM Producto WHERE EstadoProducto = 1";
        List<Producto> lista = new ArrayList<>();
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                while(answer.next()){
                    int id = answer.getInt("IdProducto");
                    String nombre = answer.getString("Nombre");
                    double stock = answer.getDouble("Stock");
                    double precio = answer.getDouble("PrecioUnitario");
                    
                    Producto p = new Producto(id,nombre,stock,precio);
                    lista.add(p);
                }
                return lista;
            }
            else{
                System.out.println("Error al conectarse ocn la base de datos");
                return Collections.emptyList();
            }
        }
        catch(SQLException e){
            System.out.println("Error al consultar los usuarios: " + e.getMessage());
            return Collections.emptyList(); 
        }
    }
    
    //consultarporId
    public Producto consultarporId(int id){
        String query = "SELECT*FROM Producto WHERE EstadoProducto = 1 AND IdProducto = ?";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int idP = answer.getInt("IdProducto");
                    String nombre = answer.getString("Nombre");
                    double stock = answer.getDouble("Stock");
                    double precio = answer.getDouble("PrecioUnitario");
                    
                    Producto p = new Producto(idP,nombre,stock,precio);
                    return p;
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
            System.out.println("Error al consultar el producto");
            return null;
        }
    }
    
    //modificar
    public boolean modificar(Producto p){
        String query = "CALL ModificarProducto(?,?,?,?)";
        
        try{
            if(con !=null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, p.getId());
                ps.setString(2,p.getNombre());
                ps.setDouble(3,p.getStock());
                ps.setDouble(4,p.getPrecioUnitario());
                
                ps.executeUpdate();
                return true;             
            }
            else{
                System.out.println("Error al conectar con la base de datos");
                return false;
            }
            
        }
        catch(SQLException e){
            System.out.println("Error al modificar el plato: " + e.getMessage());
            return false;
        }
    }
    
    //eliminar
    public boolean eliminar(int id){
        String query = "UPDATE Producto SET EstadoProducto = 2 WHERE IdProducto = ?";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);
                
                ps.executeUpdate();
                return true; 
            }
            else{
                System.out.println("Error al conectarse con la base de datos");
                return false;
            }
        }
        catch(SQLException e){
            System.out.println("Error al eliminar el producto");
            return false;
        }
    }
    
    public int contarProductos(){
        String query = "SELECT COUNT(*) AS TotalRegistros FROM Producto";
        
        try{
            Connection con = ConexionBD.conectar();
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int totalProductos = answer.getInt("TotalRegistros");
                    return totalProductos;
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
