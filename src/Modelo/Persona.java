/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author ferby
 */
public abstract class Persona {
    private int dni;
    private String Apellido;
    private String Nombre;
    private Direccion dir;
    private TipoPersona tipo;

    public Persona(int dni, String Apellido, String Nombre, Direccion dir, TipoPersona tipo) {
        this.dni = dni;
        this.Apellido = Apellido;
        this.Nombre = Nombre;
        this.dir = dir;
        this.tipo = tipo;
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

    public Direccion getIdDir() {
        return dir;
    }

    public void setIdDir(Direccion dir) {
        this.dir = dir;
    }

    @Override
    public String toString() {
        return "Persona{" + "dni=" + dni + ", Apellido=" + Apellido + ", Nombre=" + Nombre + ", idDir=" + dir + '}';
    }
    
    
    
}
