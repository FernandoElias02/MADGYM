/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author ferby
 */
public class Cliente extends Persona{
   
    private int id;
    private String Estado;

    public Cliente(int id,String Estado, int dni, String Apellido, String Nombre, int idDir) {
        super(dni, Apellido, Nombre, idDir);
        this.Estado = Estado;
        this.id = id;
    }

   

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    @Override
    public String toString() {
        return "Cliente{" + " id= " +id+ ", Estado= " + Estado + '}';
    }

   
}
    
    
    

