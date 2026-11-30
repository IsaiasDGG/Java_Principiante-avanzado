/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ej_3_radio;
import java.util.Scanner;
/**
 *
 * @author isaia
 */
public class radio_main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int resp=0;     
        
        Radio rad1=new Radio();
        
        
        do {
            System.out.println("1.Up \n2.Dow \n3.Salir");
            resp=sc.nextInt();
            
            switch (resp){
                case 1:
                    rad1.up();
                    break;
                case 2:
                    rad1.dow();
                    break;
                case 3:
                    System.out.println("saliendo");
                    break;
                default:
                    System.out.println("Respuesta no válida");
            }
            
            rad1.mostrar();
            
        }while(resp!=3);
        
    }
    
}
