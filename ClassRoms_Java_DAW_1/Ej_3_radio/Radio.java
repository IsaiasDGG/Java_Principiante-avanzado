/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_3_radio;

/**
 *
 * @author isaia
 */
public class Radio {
    double frec;
    
    
    //constructor
    public Radio(){
        frec=80.00;
    }
    public Radio(double frec){
        this.frec=frec;
    }
    
    
    
    //acciones
    
    //subir
    public void up(){
        frec+=0.5;
        if (frec>120.00){
            frec=80;
        }
    }
    
    
    //bajar
    public void dow(){
        frec-=0.5;
        if (frec<80.00){
            frec=120.00;
        }
    }
    
    //mostrar
    public void mostrar(){
        System.out.println("\nFrecuencia de la radio: "+frec);
    }
    
}
