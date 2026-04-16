/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

/**
 *
 * @author ferby
 */
public class Cliente extends Persona{
       
    PreparedStatement ps;
    Connection con;
    ResultSet rs;
    
    
    private int id;
    private Estado estado;

    public Cliente(int id,Estado estado, int dni, String Apellido, String Nombre, Direccion dir, TipoPersona tipo) {
        super(dni, Apellido, Nombre, dir, tipo);
        this.estado = estado;
        this.id = id;
    }

   

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
 
    
    
    
    public void insertCliente(int id,String estado, int dni, String apellido, String nombre, int idDir)
    {
        try {
            
            String sql = "insert into cliente (id, estado,dni,  apellido, nombre, idDir) values (?,?,?,?,?)";
            ps = con.prepareStatement(sql);
            
            ps.setInt(1, id);
            ps.setString(2, estado);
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
    
    public Cliente SelectCliente(int dni)
    {
        Direccion dir = new Direccion();
        String select = "select id, estado, apellido, nombre from cliente where dni= ?";
        try
        {
            ps = con.prepareStatement(select);
            ps.setInt(3, dni);
            rs = ps.executeQuery();
            
            while(rs.next())
            {
                this.setId(rs.getInt("id"));
                String estado = rs.getString("estado");
                if(Estado.Activo.equals(estado))
                {
                    this.setEstado(Estado.Activo);
                }
                if(Estado.Inactivo.equals(estado))
                {
                    this.setEstado(Estado.Inactivo);
                }
                
               this.setApellido(rs.getString("apellido"));
               this.setNombre(rs.getString("nombre"));
               this.setDni(dni);
               dir.setId(rs.getInt("idDir"));
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        
        return null;
    }
    
    public Cliente ObtenerClientes()
    {
        Direccion dir = new Direccion();
        String select= "select * from cliente";
        try
        {
            ps = con.prepareStatement(select);
            rs = ps.executeQuery();
            while(rs.next())
            {
                this.setId(rs.getInt("id"));
                String estado = rs.getString("estado");
                if(Estado.Activo.equals(estado))
                {
                    this.setEstado(Estado.Activo);
                }
                if(Estado.Inactivo.equals(estado))
                {
                    this.setEstado(Estado.Inactivo);
                }
                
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
    