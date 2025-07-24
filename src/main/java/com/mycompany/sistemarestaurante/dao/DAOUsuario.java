
package com.mycompany.sistemarestaurante.dao;
import java.sql.*;
import com.mycompany.sistemarestaurante.model.*;
import java.util.*;
import java.time.*;

public class DAOUsuario {
    
    //Método del Login
    public Usuario ingresar(int documento, String clave){
        String query = "SELECT*FROM Usuario WHERE Documento = ? AND Clave = ?";
        try{
            Connection con = ConexionBD.conectar();
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, documento);
                ps.setString(2, clave);
                
                ResultSet answer = ps.executeQuery();

                if(answer.next()){
                    int idU = answer.getInt("IdUsuario");
                    int doc = answer.getInt("Documento");
                    String nombre = answer.getString("NombreCompleto");
                    String rol = answer.getString("Rol");
                    String correo = answer.getString("Correo");
                    String claveU = answer.getString("Clave");
                    String celular = answer.getString("Celular");
                    
                    Usuario user = new Usuario(idU,doc,nombre,rol,correo,claveU,celular);
                    return user;
                }
                else{
                    return null;
                }
               
            }
            else{
                System.out.println("No se pudo conectar con la base de datos");
                return null;
            }
        }
        catch(SQLException e){
            System.out.println("Error al hacer la busqueda: " + e.getMessage());
            return null;
        }
    }
    
    //Método registrar cocineros
    public boolean registrar(Cocinero c){
        String query = "INSERT INTO Usuario (Documento, NombreCompleto, Rol, Correo, Clave, Celular, FechaRegistro, Especialidad) VALUES (?,?,?,?,?,?,?,?)";
        
        try{
            Connection con = ConexionBD.conectar();
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, c.getDocumento());
                ps.setString(2, c.getNombreCompleto());
                ps.setString(3, c.getRol());
                ps.setString(4, c.getCorreo());
                ps.setString(5, c.getClave());
                ps.setString(6, c.getCelular());
                ps.setDate(7,java.sql.Date.valueOf(c.getFechaRegistro()));
                ps.setString(8, c.getEspecialidad());

                ps.executeUpdate();
                return true;
            }
            else{
                System.out.println("No se pudo conectar con la base de datos");
                return false;
            }
        }
        catch(SQLException e){
            System.out.println("Error al registrar: " + e.getMessage());
            return false;
        }
    }
    
    //Metodo registrar Admin,Mesero y Cajero
    public boolean registrar(Usuario u){
        String query = "INSERT INTO Usuario (Documento, NombreCompleto, Rol, Correo, Clave, Celular, FechaRegistro) VALUES (?,?,?,?,?,?,?)";
        
        try{
            Connection con = ConexionBD.conectar();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, u.getDocumento());
            ps.setString(2, u.getNombreCompleto());
            ps.setString(3, u.getRol());
            ps.setString(4, u.getCorreo());
            ps.setString(5, u.getClave());
            ps.setString(6, u.getCelular());
            ps.setDate(7,java.sql.Date.valueOf(u.getFechaRegistro()));
            
            ps.executeUpdate();
            System.out.println("Registrado con exito");
            return true;
        }
        catch(SQLException e){
            System.out.println("Error al registrar: " + e.getMessage());
            return false;
        }
    }
    
    public List<Usuario> consultar(){
        String query = "SELECT*FROM Usuario WHERE EstadoUsuario = 1";
        List<Usuario> lista = new ArrayList<>();
        try{
            Connection con = ConexionBD.conectar();
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                while(answer.next()){
                    int id = answer.getInt("IdUsuario");
                    int doc = answer.getInt("Documento");
                    String nombre = answer.getString("NombreCompleto");
                    String rol = answer.getString("Rol");
                    String correo = answer.getString("Correo");
                    String clave = answer.getString("Clave");
                    String celular = answer.getString("Celular");
                    LocalDate fechaRegistro = answer.getDate("FechaRegistro").toLocalDate();
                    
                    if(rol.equals("Cocinero")){
                        String especialidad = answer.getString("Especialidad");
                        Cocinero c = new Cocinero(especialidad,id,doc,nombre,rol,correo,clave,celular,fechaRegistro);
                        lista.add(c);
                    }
                    else{
                        Usuario u = new Usuario(id,doc,nombre,rol,correo,clave,celular,fechaRegistro);
                        lista.add(u);
                    }
                }
                return lista;
            }
            else{
                System.out.println("Error al conectar la base de datos");
                return Collections.emptyList();
            }       
        }
        catch(SQLException e){
            System.out.println("Error al realizar la consulta: " + e.getMessage());
            return Collections.emptyList();
        }   
    }
    
    public Usuario consultarPorId(int id){
        String query = "SELECT*FROM Usuario WHERE IdUsuario = ? AND EstadoUsuario = 1";
        
        try{
            Connection con = ConexionBD.conectar();
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1,id);
                ResultSet answer = ps.executeQuery();
                
                if (answer.next()) { 
                    int idU = answer.getInt("IdUsuario");
                    int doc = answer.getInt("Documento");
                    String nombre = answer.getString("NombreCompleto");
                    String rol = answer.getString("Rol");
                    String correo = answer.getString("Correo");
                    String clave = answer.getString("Clave");
                    String celular = answer.getString("Celular");
                    LocalDate fechaRegistro = answer.getDate("FechaRegistro").toLocalDate();

                    if (rol.equals("Cocinero")) {
                        String especialidad = answer.getString("Especialidad");
                        return new Cocinero(especialidad, idU, doc, nombre, rol, correo, clave, celular, fechaRegistro);
                    } else {
                        return new Usuario(idU, doc, nombre, rol, correo, clave, celular, fechaRegistro);
                    }
                } 
                else {
                    System.out.println("No se encontró el usuario con ID: " + id);
                    return null;
                }
            }
            else{
                System.out.println("Error al conectarse a la base de datos");
                return null;
            }
        }
        catch(SQLException e){
            System.out.println("Error al realizar la consulta" + e.getMessage());
            return null;
        }
    }
    
    public boolean modificar(Usuario user) {
        String query;
        boolean esCocinero = user instanceof Cocinero;

        if (esCocinero) {
            query = "CALL ModificarCocinero(?,?,?,?,?,?,?)";
        } else {
            query = "CALL ModificarUsuario(?,?,?,?,?,?)";
        }

        try {
            Connection con = ConexionBD.conectar();
            if (con != null) {
                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, user.getId());
                ps.setLong(2, user.getDocumento());
                ps.setString(3, user.getNombreCompleto());
                ps.setString(4, user.getRol());
                ps.setString(5, user.getCorreo());
                ps.setString(6, user.getCelular());

                if (esCocinero) {
                    Cocinero c = (Cocinero) user;
                    ps.setString(7, c.getEspecialidad());
                }

                ps.executeUpdate();
                return true;

            } else {
                System.out.println("Error al conectar con la base de datos");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error al modificar: " + e.getMessage());
            return false;
        }
    }
    
    public boolean eliminar(int id){
        String query = "UPDATE Usuario SET EstadoUsuario = 2 WHERE IdUsuario = ?";
        try{
            Connection con = ConexionBD.conectar();
            if(con !=null){
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, id);
                
                ps.executeUpdate();
                return true;
            }
            else{
                System.out.println("Error al conectar con la base de datos");
                return false;
            }
        }
        catch(SQLException e){
            System.out.println("Error al eliminar el usuario: " + e.getMessage());
            return false;
        }
    }
    
    public int contarUsuarios(){
        String query = "SELECT COUNT(*) AS TotalRegistros FROM Usuario";
        
        try{
            Connection con = ConexionBD.conectar();
            if(con != null){
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet answer = ps.executeQuery();
                
                if(answer.next()){
                    int totalUsuarios = answer.getInt("TotalRegistros");
                    return totalUsuarios;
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
            System.out.println("Error al contar los usuarios");
            return 0;
        }
    }

}
