/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ej_4_vehiculo;

/**
 *
 * @author isaia
 */
public class Consecionario_Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Vehiculo v1= new Vehiculo();
        Vehiculo v2= new Vehiculo("coche",4);
        
        //no se puede ver ni modificar usando llamadas desde el main a los atributos de la clase.
        /*System.out.println(v2.tipo);
        System.out.println(v2.ruedas);
        v2.ruedas=2;
        */
        
        System.out.println(v2.getTipo());
        v2.setRuedas(5);
        //v2.mostrar();
        System.out.println(v2);
        
        
        Vehiculo v3;
        Vehiculo v4=new Vehiculo ("moto",2);
        
        v3=v4;
        v3.setRuedas(8);
        
        System.out.println(v3.getRuedas());
        System.out.println(v4.getRuedas());
        
        Vehiculo v5=new Vehiculo("coche",4);
        Vehiculo v6= new Vehiculo(v5);
        
        
        
    }
    
}
