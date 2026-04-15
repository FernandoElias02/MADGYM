/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author ferby
 */
public class Usuario extends Persona{
    
  private int id;
  private String pass;

    public Usuario(int id, String pass, int dni, String Apellido, String Nombre, int idDir) {
        super(dni, Apellido, Nombre, idDir);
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
  
  
  
  
    
}
