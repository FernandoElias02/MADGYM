/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;

/**
 *
 * @author ferby
 */
public class Usuario extends Persona{
    
    Connection con;
    ResultSet rs;
    PreparedStatement ps;
    
    
  private int id;
  private String pass;

    public Usuario(int id, String pass, int dni, String Apellido, String Nombre, Direccion dir, TipoPersona tipo) {
        super(dni, Apellido, Nombre, dir, tipo);
        this.id = id;
        this.pass = pass;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    @Override
    public String toString() {
        return "Usuario{" + "id=" + id + ", pass=" + pass + '}';
    }
  
  
  public void insertUsuario(int id, String pass, int dni, String apellido, String nombre, int idDir)
    {
        try {
            
            String sql = "insert into cliente (id, pass,dni,  apellido, nombre, idDir) values (?,?,?,?,?,?)";
            ps = con.prepareStatement(sql);
            
            ps.setInt(1, id);
            ps.setString(2, pass);
            ps.setInt(3, dni);
            ps.setString(4, apellido);
            ps.setString(5, nombre);
            ps.setInt(6, idDir);
            ps.executeUpdate();
            ps.close();
            
        }catch(SQLException e)
        {
            System.out.println("Error al insertar");
            e.printStackTrace();

        }
        
        
    }
  
  
    public Boolean loginUsuario(int dni, String pass)
    {
        boolean log = false;
        String select = "select id, pass, apellido, nombre from usuario where dni= ? and pass= ?";
        try
        {
            ps = con.prepareStatement(select);
            ps.setInt(3, dni);
            ps.setString(2, pass);
            rs = ps.executeQuery();
            
            while(rs.next())
            {
                log = true;
                
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        
        return log;
    }
    
    public Cliente selectUsuario(int nombre)
    {
        Direccion dir = new Direccion();
        String select = "select id, pass, apellido, nombre from usuario where nombre= ?";
        try
        {
            ps = con.prepareStatement(select);
            ps.setInt(5, nombre);
            rs = ps.executeQuery();
            
            while(rs.next())
            {
                this.setId(rs.getInt("id"));
                this.setPass(rs.getString("pass"));
                this.setApellido(rs.getString("apellido"));
                this.setNombre(rs.getString("nombre"));
                this.setDni(rs.getInt("dni"));
                dir.setId(rs.getInt("idDir"));
                
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        
        return null;
    }
    
    public Cliente obtenerUsuarios()
    {
        Direccion dir = new Direccion();
        String select= "select * from usuario";
        try
        {
            ps = con.prepareStatement(select);
            rs = ps.executeQuery();
            while(rs.next())
            {
                this.setId(rs.getInt("id"));
                this.setPass(rs.getString("pass"));
                this.setApellido(rs.getString("apellido"));
                this.setNombre(rs.getString("nombre"));
                this.setDni(rs.getInt("dni"));
                dir.setId(rs.getInt("idDir"));
                
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return null;
    }
    
}
