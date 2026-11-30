/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_5_Juego_Prueba;

/**
 *
 * @author isaia
 */
public class Persona {
    //atributo
    private String nombre;
    private int edad;
    
    //constructor
    public Persona(String nombre, int edad){
        this.nombre=nombre;
        this.edad=edad;
    }
    //constructor copia
    public Persona (Persona p){
        nombre=p.nombre;
        edad=p.edad;
    }
    
    //getter y setter
    //getter
    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }
    //setter
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setEdad(int edad){
        this.edad=edad;
    }
    
    //toString

    @Override
    public String toString() {
        return "Persona{" + "nombre=" + nombre + ", edad=" + edad + '}';
    }
    
}
