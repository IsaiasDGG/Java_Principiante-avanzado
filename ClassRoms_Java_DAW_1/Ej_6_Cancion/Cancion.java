/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_6_Cancion;

/**
 *
 * @author isaia
 */
public class Cancion {
    private String titulo;
    private String artisca;
    private int duracion;
    
    
    //constructor
    public Cancion (String titulo, String artista, int duracion){
        this.titulo=titulo;
        this.artisca=artista;
        this.duracion=duracion;
    }
    
    //acciones mostrar getter
    public String getTitulo(){
        return titulo;
    }
    
    public int getDuracion(){
        return duracion;
    }

    @Override
    public String toString() {
        return "Cancion{" + "titulo=" + titulo + ", duracion=" + duracion + '}';
    }
    
    
    
    
    //acciones setter
    public void setDuracion(int duracion){
        this.duracion=duracion;
    }
    
    
    
    
    
    
    
    
    
}
