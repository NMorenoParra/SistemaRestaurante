package com.mycompany.sistemarestaurante.dao;
import java.sql.*;
import com.mycompany.sistemarestaurante.model.*;
import java.util.*;
import java.time.*;

public class DAOMovimientoContable {
    private Connection con;

    public DAOMovimientoContable() {
        this.con = ConexionBD.conectar();
    }
    
    //registro
    public boolean registrar(MovimientoContable mov){
        String query = "INSERT INTO MovimientoContable(Tipo,Descripcion,Monto,FechaHora) VALUES (?,?,?,?)";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1,mov.getTipo());
                ps.setString(2, mov.getDescripcion());
                ps.setDouble(3,mov.getMonto());
                ps.setTimestamp(4, Timestamp.valueOf(mov.getFechaHora()));
                
                ps.executeUpdate();
                return true;
            }
            else{
                System.out.println("Error al conectarse con la base de datos");
                return false;
            }
        }
        catch(SQLException e){
            System.out.println("Error al registrar el movimiento");
            return false;
        }
    }
    
    //consultar
    public List<MovimientoContable> consultar(){
        String query = "SELECT*FROM MovimientoContable WHERE EstadoMovimiento = 1";
        List<MovimientoContable> lista = new ArrayList<>();
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                while(answer.next()){
                    int id = answer.getInt("IdMovimiento");
                    String tipo = answer.getString("Tipo");
                    String descripcion = answer.getString("Descripcion");
                    double monto = answer.getDouble("Monto");
                    LocalDateTime fechaHora = answer.getTimestamp("FechaHora").toLocalDateTime();
                    
                    MovimientoContable mov = new MovimientoContable(id,tipo,descripcion,monto,fechaHora);
                    lista.add(mov);
                }
                
                System.out.println(lista.toString());
                return lista;
            }
            else{
                System.out.println("Error al conectarse con la base de datos");
                return Collections.emptyList();
            }
            
        }
        catch(SQLException e){
            System.out.println("Error al consultar los movimientos: " + e.getMessage());
            return Collections.emptyList();
        }
    }
    
    
    //consultar por id
    public MovimientoContable consultarPorId(int id){
        String query = "SELECT*FROM MovimientoContable WHERE EstadoMovimiento = 1 AND IdMovimiento = ?";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1,id);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int idM = answer.getInt("IdMovimiento");
                    String tipo = answer.getString("Tipo");
                    String descripcion = answer.getString("Descripcion");
                    double monto = answer.getDouble("Monto");
                    LocalDateTime fechaHora = answer.getTimestamp("FechaHora").toLocalDateTime();
                    
                    MovimientoContable mov = new MovimientoContable(idM,tipo,descripcion,monto,fechaHora);
                    return mov;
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
            System.out.println("Error al consultar el movimiento: " + e.getMessage());
            return null;
        }
    }
    
    //modificar
    public boolean modificar(MovimientoContable mov){
        String query = "CALL ModificarMovimiento(?,?,?,?)";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, mov.getId());
                ps.setString(2,mov.getTipo());
                ps.setString(3,mov.getDescripcion());
                ps.setDouble(4,mov.getMonto());
                
                ps.executeUpdate();
                return true;
            }
            else{
                System.out.println("Error al conectarse con la base de datos");
                return false;
            }
        }
        catch(SQLException e){
            System.out.println("Error al modificar movimiento: " +e.getMessage());
            return false;
        }
    }
    
    
    //Eliminar
    public boolean eliminar(int id){
        String query = "UPDATE MovimientoContable SET EstadoMovimiento = 2 WHERE IdMovimiento=?";
        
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
            System.out.println("Error al eliminar el movimiento");
            return false;
        }
    }
    
    public int contarMovimientos(){
                String query = "SELECT COUNT(*) AS TotalRegistros FROM MovimientoContable";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int totalMovimientos = answer.getInt("TotalRegistros");
                    return totalMovimientos;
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
