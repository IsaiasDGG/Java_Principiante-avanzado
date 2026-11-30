/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_6_Cancion;

/**
 *
 * @author isaia
 */
public class PlayList {
    //atributos
    private String nombre;
    private Cancion cancion1;
    private Cancion cancion2;
    
    //Constructor
    public PlayList(String nombre){
        this.nombre=nombre;
    }
    //mostrar

    @Override
    public String toString() {
        return "PlayList{" + "nombre=" + nombre + ", cancion1=" + cancion1 + ", cancion2=" + cancion2 + '}';
    }
    
    //modificaciones Setter
    
    //acciones agregar cancion
    
    public void agregarCancion1(Cancion c){
        cancion1=c;
    }
    public void agregarCancion2(Cancion c){
        cancion2=c;
    }
    
}
