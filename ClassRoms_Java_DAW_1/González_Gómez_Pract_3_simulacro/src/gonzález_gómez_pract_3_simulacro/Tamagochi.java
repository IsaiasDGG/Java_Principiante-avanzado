/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gonzález_gómez_pract_3_simulacro;

/**
 *
 * @author isaia
 */
public class Tamagochi {
    //atributos
    private String nombre;
    private int hambre;
    private int diversion;
    private int energia;
    private boolean vivo;
    
    //Constructor
    public Tamagochi (String nombre){
        this.nombre=nombre;
        hambre=50;
        diversion=50;
        energia=50;
        vivo=true;
        
    }
    
    //Getter
    
    public String getNombre(){
        return nombre;
        
    }
    
    public int getHambre(){
        return hambre;
    }
    
    public int getDiversion(){
        return diversion;
    }
    
    public int getEnergia(){
        return energia;
    }
    
    public boolean isVivo(){
        return vivo;
    }
    
    //setter
    
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setHambre(int hambre){
        this.hambre=hambre;
    }
    public void setDiversion(int diversion){
        this.diversion=diversion;
        
    }
    public void setEnergia(int energia){
        this.energia=energia;
    }
    public void setVivo(boolean vivo){
        this.vivo=vivo;
    }
    
    //toString

    @Override
    public String toString() {
        return "\nTu creatura: " + nombre + ",\n tiene= "+hambre+ " de hambre" + ",\n su diversion está al =" + diversion +"%"+ "\n y su  energia es= " + energia;
    }
    
    
    //acciones-metodos-funciones
    
    public void alimentar(){
        hambre-=20;
        energia-=5;
        if (hambre<=0){
            hambre=0;
        }
        if(energia<0){
            energia=0;
        }
        
    }
    
    public void jugar(){
        diversion+=25;
        hambre+=10;
        if (diversion>100) {
            diversion=100;
        }
        if (hambre>100) {
            hambre=100;
        }
    }
    
    public void dormir(){
        energia+=40;
        diversion-=5;
        if (energia>100) {
            energia=100;
        }
        if (diversion<0) {
            diversion=0;
        }
    }
    
    public void pasarTiempo(){
        hambre+=10;
        diversion-=10;
        energia-=5;
        
        if (hambre<100) {
            hambre=100;
        }
        if (diversion<0){
            diversion=0;
        }
        if (energia>0){
            energia=0;
        }
    }
    public void comprobarVida(){
        if (hambre==100) {
            vivo=false;
            System.out.println("Se murió de inanición");
        }else if( diversion==100){
            vivo=false;
            System.out.println("Se murió con una sonrisa muy grande");
        }else if (energia==100){
            vivo=false;
            System.out.println("se murió por exceso de azucar");
        }else if (hambre==0) {
            vivo=false;
            System.out.println("se murio por comerselo todo");
        }else if(diversion==0){
            vivo=false;
            System.out.println("le dió depresión y se murió");
        }else if (energia==0){
            vivo=false;
            System.out.println("se murició por falta de azucar");
        }
        
    }
    
    
    
    
    
    
    
    
    
}
