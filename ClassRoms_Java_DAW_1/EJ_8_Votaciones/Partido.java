/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_7_Auto.EJ_8_Votaciones;

/**
 *
 * @author isaia
 */
public class Partido {
    //Atributo
    private String nombre;
    private String sede;
    private int integrantes;
    private final boolean derecha;
    
    //Constructor
    public Partido(String nombre, String sede, int integrantes, boolean derecha){
        this.nombre=nombre;
        this.sede=sede;
        this.integrantes=integrantes;
        this.derecha=derecha;
    }
    
    
    
    //getter
    public String getNombre(){
        return nombre;
    }
    public String getSede(){
        return sede;
    }
    public int getIntegrantes(){
        return integrantes;
    }
    public boolean isDerecha(){
        return derecha;
    }
    
    //setter
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setIntegrantes(int integrantes){
        this.integrantes=integrantes;
    }
    
    //tostring

    @Override
    public String toString() {
        if (derecha) {
            return "Partido:" + "nombre=" + nombre + ". Es de derecha";
        }else{
            return "Partido:" + "nombre=" + nombre + ". Es de izquierda";
        }
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
}
