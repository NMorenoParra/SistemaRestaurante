package com.mycompany.sistemarestaurante.dao;

import java.sql.*;
import com.mycompany.sistemarestaurante.model.*;
import java.util.*;

public class DAOPlato {
    private Connection con;

    public DAOPlato() {
        this.con = ConexionBD.conectar();
    }
    
    //registrar
    public boolean registrar(Plato p){
        String query1 = "INSERT INTO Plato (Nombre,Descripcion,Precio,Categoria) VALUES (?,?,?,?)";
        String query2 = "INSERT INTO IngredientePlato(Producto,Plato,Cantidad) VALUES (?,?,?)";
        
        try{
            if(con != null){
                
                PreparedStatement ps = con.prepareStatement(query1,Statement.RETURN_GENERATED_KEYS);
                ps.setString(1,p.getNombre());
                ps.setString(2,p.getDescripcion());
                ps.setDouble(3,p.getPrecio());
                ps.setString(4, p.getCategoria());

                ps.executeUpdate();
                
                ResultSet rs = ps.getGeneratedKeys();
                int idPlato =-1;
                
                if(rs.next()){
                    idPlato = rs.getInt(1);
                }
                
                for(IngredientePlato i : p.getIngredientes()){
                    PreparedStatement ps2 = con.prepareStatement(query2);
                    ps2.setInt(1,i.getProducto().getId());
                    ps2.setInt(2, idPlato);
                    ps2.setDouble(3, i.getCantidad());
                    
                    ps2.executeUpdate();
                }
                
                return true;
            }
            else{
                System.out.println("Error al conectarse con la base de datos");
                return false;
            }
        }
        catch(SQLException e){
            System.out.println("Error al registrar el plato: " +e.getMessage());
            return false;
        }
    }
    
    //consultar
    public List<Plato> consultar(){
        String query = "CALL ConsultarPlatos()";
        List<Plato> lista = new ArrayList<>();
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();
                
                Plato platoActual = null;
                int idAnterior = -1;
                
                while(rs.next()){
                    int idP = rs.getInt("IdPlato");
                    
                    if(idP != idAnterior){
                        String nombre = rs.getString("NombrePlato");
                        String descripcion = rs.getString("Descripcion");
                        String categoria = rs.getString("Categoria");
                        double precio = rs.getDouble("PrecioPlato");
                        
                        platoActual = new Plato(idP, nombre, descripcion, categoria);
                        platoActual.setPrecio(precio);
                        lista.add(platoActual);
                        
                    }
                    
                    String nombreProducto = rs.getString("Producto");
                    double cantidad = rs.getDouble("Cantidad");
                    double precioUnitario = rs.getDouble("PrecioUnitario");

                    Producto producto = new Producto();
                    producto.setNombre(nombreProducto);
                    producto.setPrecioUnitario(precioUnitario);

                    IngredientePlato ingrediente = new IngredientePlato();
                    ingrediente.setProducto(producto);
                    ingrediente.setCantidad(cantidad);
                    ingrediente.setPlato(platoActual);

                    platoActual.getIngredientes().add(ingrediente);
                    
                    idAnterior = idP;
                }
                
                return lista;
            }
            else{
                System.out.println("Error al conectarse con la base de datos");
                return Collections.emptyList();
            }
        
        }
        catch(SQLException e){
            System.out.println("Error al consultar los platos: " + e.getMessage());
            return Collections.emptyList();
        }
    }
    
    //consultar por Id
    public Plato consultarPorId(int id){
        String query = "SELECT*FROM Plato WHERE EstadoPlato = 1 AND IdPlato = ?";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int idP = answer.getInt("IdPlato");
                    String nombre = answer.getString("Nombre");
                    String descripcion = answer.getString("Descripcion");
                    Double precio = answer.getDouble("Precio");
                    String categoria = answer.getString("Categoria");
                    
                    Plato p = new Plato(idP,nombre,descripcion,precio,categoria);
                    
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
            System.out.println("Error al consultar el plato: " + e.getMessage());
            return null;
        }
    }
    
    public boolean modificar(Plato p){
        String query = "CALL ModificarPlato(?,?,?,?,?)";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, p.getId());
                ps.setString(2, p.getNombre());
                ps.setString(3, p.getDescripcion());
                ps.setDouble(4, p.getPrecio());
                ps.setString(5, p.getCategoria());
                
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
    
    public boolean eliminar(int id){
        String query = "UPDATE Plato SET EstadoPlato = 2 WHERE IdPlato = ?";
        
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
            System.out.println("Error al eliminar el plato");
            return false;
        }
    }
    
    public int contarPlatos(){
        String query = "SELECT COUNT(*) AS TotalRegistros FROM Plato";
        
        try{
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int totalPlatos = answer.getInt("TotalRegistros");
                    return totalPlatos;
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
