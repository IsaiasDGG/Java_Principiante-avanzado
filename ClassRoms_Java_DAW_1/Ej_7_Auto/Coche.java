/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_7_Auto;

/**
 *
 * @author isaia
 */
public class Coche {
    //atributos
    private String modelo;
    private int ruedas;
    private Motor m;
    
    
    //Coonstructor 
    public Coche (String modelo, String marca, int cc){
        this.modelo=modelo;
        ruedas=4;
        m=new Motor(marca,cc);//RELACION DE COMPOSICION
    }
    
    //getter
    public String getModelo(){
        return modelo;
    }
    public int getRuedas(){
        return ruedas;
    }
    public Motor getMotor(){
        return m;
    }
    
    
    //setter
    
    public void setModelo(String modelo){
        this.modelo=modelo;
    }
    public void setRuedas(int ruedas){
        this.ruedas=ruedas;
    }
    public void setMotor(Motor m){
        this.m=m;
    }
}
