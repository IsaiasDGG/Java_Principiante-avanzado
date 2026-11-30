/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ej_5_Juego_Prueba;

/**
 *
 * @author isaia
 */
public class JuegoPrueba_Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //creacion de variables
        Persona p1=new Persona("Juan",18);
        //jugador
        Jugador j1=new Jugador("polli",p1);
        
        j1.getP().setNombre("Juan Miguel");
        
        p1=null;
        System.out.println(j1);//relación de agregación, ya que no están estrechamente relacionados y en contenido se apunta tanto por p1 como por j1, asiq si muere p1, j1 sigue teniendo la dirección evitando que muera.
        
        
        
    }
    
}
