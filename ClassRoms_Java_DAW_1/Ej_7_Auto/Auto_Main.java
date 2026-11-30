/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ej_7_Auto;

/**
 *
 * @author isaia
 */
public class Auto_Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Coche c1=new Coche("Ford","03F",2500);
        System.out.println(c1);
        c1=null;
        System.out.println(c1.getMotor());
        
                
        
    }
    
}
