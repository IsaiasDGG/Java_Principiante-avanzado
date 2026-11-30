/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_4_vehiculo;

/**
 *
 * @author isaia
 */
public class Vehiculo {
    
    //atributos
    private String  tipo;
    private int ruedas;
    
    
    //Constructores

    public Vehiculo() {
    }
    
    public Vehiculo(String tipo, int ruedas) {
        this.tipo = tipo;
        this.ruedas = ruedas;
    }
    
    //constructor copia
    public Vehiculo(Vehiculo v){
        tipo=v.tipo;
        ruedas=v.ruedas;
    }
    
    //acciones
    
    //getter-mostrar

    public String getTipo() {
        return tipo;
    }

    public int getRuedas() {
        return ruedas;
    }
    /*
    public void mostrar(){
        System.out.println("el tipo es: "+tipo+"\nruedas: "+ruedas);
    }
    */

    @Override //estoy sobreescribiendo la clase padre que hereda la función toString de la clase "public class Object"
    public String toString() {
        return "Vehiculo{" + "tipo=" + tipo + ", ruedas=" + ruedas + '}';
    }
    
    
    
    
    //setter-modificar
    public void setRuedas(int ruedas) {
        this.ruedas = ruedas;
    }
    
    
    
    
    
}
