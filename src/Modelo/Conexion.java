/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author ferby
 */
public class Conexion {
    
    Connection con = null;
    
    
    public Connection conectar()
    {
        
        String url = "jdbc:mysql://localhost/practica";
        String user = "root";
        String password = "";
        
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
//            JOptionPane.showMessageDialog(null, "Conexion establecida correctamente");
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e + "Error en la conexion");
        }
        return con;
    }   
    
}
