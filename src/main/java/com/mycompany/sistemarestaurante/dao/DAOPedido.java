
package com.mycompany.sistemarestaurante.dao;

import java.sql.*;
import com.mycompany.sistemarestaurante.model.*;
import java.time.*;
import java.util.*;

public class DAOPedido {
    private Connection con;

    public DAOPedido() {
        this.con = ConexionBD.conectar();
    }
    
    //registrar
    public boolean registrar(Pedido pe){
        String query1 = "INSERT INTO Pedido (Mesa,Usuario,FechaHora,ValorTotal) VALUES(?,?,?,?)";
        String query2 = "INSERT INTO DetallePedido(Pedido,Plato,Cantidad,Subtotal) VALUES (?,?,?,?)";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query1,Statement.RETURN_GENERATED_KEYS);
                ps.setInt(1, pe.getMesa().getId());
                ps.setInt(2, pe.getUsuario().getId());
                ps.setTimestamp(3,Timestamp.valueOf(pe.getFechaHora()));
                ps.setDouble(4, pe.calcularTotal());
                
                ps.executeUpdate();
                
                ResultSet answer = ps.getGeneratedKeys();
                int idPedido = -1;
                
                if(answer.next()){
                    idPedido = answer.getInt(1);
                }
                
                for(DetallePedido d : pe.getDetalles()){
                    PreparedStatement ps2 = con.prepareStatement(query2);
                    ps2.setInt(1, idPedido);
                    ps2.setInt(2, d.getPlato().getId());
                    ps2.setInt(3, d.getCantidad());
                    ps2.setDouble(4, d.calcularSubtotal());
                    
                    ps2.executeUpdate();
                }
                
                return true;
                
            }
            else{
                System.out.println("Error al conectar con la base de datos");
                return true;
            }
        }
        catch(SQLException e){
            System.out.println("Error al registrar el pedido: " + e.getMessage());
        return false;
        }
    }
    
    //consultar
    public List<Pedido> consultar(){
        String query = "CALL ConsultarPedidos()";
        List<Pedido> lista = new ArrayList<>();
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                Pedido pedidoActual = null;
                int idAnterior = -1;
                
                while(answer.next()){
                    int idPedido = answer.getInt("IdPedido");
                    
                    if(idPedido != idAnterior){
                        int idM = answer.getInt("IdMesa");
                        
                        Mesa mesa = new Mesa();
                        mesa.setId(idM);
                        
                        String nombreUsuario = answer.getString("AtendidoPor");
                        
                        Usuario user = new Usuario();
                        user.setNombreCompleto(nombreUsuario);
                        
                        LocalDateTime fechaHora = answer.getTimestamp("FechaHora").toLocalDateTime();
                        String estado = answer.getString("EstadoPedido");
                        double total = answer.getDouble("ValorTotal");
                        
                        pedidoActual = new Pedido(idPedido,mesa,user,fechaHora,estado,total);
                        lista.add(pedidoActual);
                    }
                    
                    String nombrePlato = answer.getString("Plato");
                    int cantidad = answer.getInt("Cantidad");
                    
                    Plato pl = new Plato();
                    pl.setNombre(nombrePlato);
                    
                    DetallePedido det = new DetallePedido();
                    det.setPlato(pl);
                    det.setCantidad(cantidad);
                    
                    pedidoActual.getDetalles().add(det);
                    
                    idAnterior = idPedido;
                }
                
                return lista;
            }
            else{
                System.out.println("Error al conectar con la base de datos");
                return Collections.emptyList();
            }
        }
        catch(SQLException e){
            System.out.println("Error al consultar los pedidos: " + e.getMessage());
            return Collections.emptyList();
        }
    }
    
    //consultar por id
    public Pedido consultarPorId(int id){
        String query = "SELECT*FROM Pedido WHERE IdPedido = ?";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int idPedido = answer.getInt("IdPedido");
                    int idMesa = answer.getInt("Mesa");
                    String estado = answer.getString("Estado");
                    Mesa mesa  = new Mesa();
                    mesa.setId(idMesa);
                    
                    
                    Pedido pe = new Pedido(idPedido,mesa,estado);
                    return pe;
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
            System.out.println("Error al consultar el pedido: " + e.getMessage());
            return null;
        }
    }
    
    //modificar
    public boolean modificar(Pedido p){
      String query = "CALL ModificarPedido(?,?)";
      
      try{
          if(con != null){
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, p.getId());
            ps.setInt(2,p.getMesa().getId());
            
            ps.executeUpdate();
                
            return true;
          }
          else{
              System.out.println("Error al conectarse con la base de datos");
              return false;
          }
      }
      catch(SQLException e){
          System.out.println("Error al modificar el pedido: " + e.getMessage());
          return false;
      }
    }
    
    public boolean modificarEstado(int id) {
       String query = "UPDATE Pedido SET Estado = ? WHERE IdPedido = ?";

       try {
           if (con != null) {
               Pedido pedido = consultarPorId(id);

               if (pedido == null) {
                   System.out.println("No se encontró el pedido con ID: " + id);
                   return false;
               }

               String nuevoEstado = pedido.getEstado().equals("Pendiente") ? "Entregado" : "Pendiente";

               PreparedStatement ps = con.prepareStatement(query);
               ps.setString(1, nuevoEstado);
               ps.setInt(2, id);
               ps.executeUpdate();

               return true;
           } else {
               System.out.println("Error al conectar con la base de datos");
               return false;
           }
       } catch (SQLException e) {
           System.out.println("Error al modificar estado de pedido: " + e.getMessage());
           return false;
       }
   }

    
    public int contarPedidos(){
        String query = "SELECT COUNT(*) AS TotalRegistros FROM Pedido";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int totalPedidos = answer.getInt("TotalRegistros");
                    return totalPedidos;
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
