/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author ferby
 */
public class Persona {
    private int dni;
    private String Apellido;
    private String Nombre;
    private int idDir;

    public Persona(int dni, String Apellido, String Nombre, int idDir) {
        this.dni = dni;
        this.Apellido = Apellido;
        this.Nombre = Nombre;
        this.idDir = idDir;
    }

    
    
    
    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public int getIdDir() {
        return idDir;
    }

    public void setIdDir(int idDir) {
        this.idDir = idDir;
    }

    @Override
    public String toString() {
        return "Persona{" + "dni=" + dni + ", Apellido=" + Apellido + ", Nombre=" + Nombre + ", idDir=" + idDir + '}';
    }
    
    
    
}
