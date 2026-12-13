/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gonzález_gómez_simulacro_pract_3;

/**
 *
 * @author isaia
 */
public class Jugador {
    private String nombre;
    private String posicion;
    private double precio;
    

    //constructor

    public Jugador(String nombre, String posicion, double precio){
    this.nombre=nombre;
    this.posicion=posicion;
    this.precio=precio;
        
    }
    //getter
    public String getNombre(){
        return nombre;
    }
    public String getPosicion(){
        return posicion;
    }
    public double getPrecio(){
        return precio;
    }
    //setter no es necesario.
    
    //Tostring

    @Override
    public String toString() {
        return "nombre= " + nombre + ", posicion= " + posicion + ", precio=" + precio;
    }
    
    
    
    
}