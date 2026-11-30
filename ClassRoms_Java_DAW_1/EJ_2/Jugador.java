/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EJ_2;

/**
 *
 * @author isaia
 */
public class Jugador {
    
    //Propiedaes, atributos o campos.
    String nombre;
    int vida;
    int fuerza;
    boolean estado; //vivo =true, false=muerto.
        
    //Constructores
    
    public Jugador(String nombre){
        this.nombre=nombre;
        estado=true;
        vida= (int)(Math.random()*100+1);
        fuerza=100-vida;
    }
    
    
    
    
    
    
    //comportamientos_metodos_funciones.
    
    //mostrar
    public void mostrar(){
        String estado;
        
        //está vivo?
        
        if (this.estado){
            estado="Está vivo";
        }else{
            estado="Está muerto";
        }
        
        System.out.println("\nNombre: "+nombre+"\nVida: "+vida+"\nFuerza: "+fuerza+"\nEstado: "+estado);
    }
    
    public int pegar(){
        return fuerza;
    }
    
    public void reducir(int num){
        vida-=num;
        estaVivo();
                
    }
    
    public void estaVivo(){
        if (vida<=0){
            estado=false;
        }
    }
    
    
    
    
    
    
    
    
    
}
