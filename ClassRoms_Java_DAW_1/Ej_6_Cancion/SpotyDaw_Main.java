/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ej_6_Cancion;

/**
 *
 * @author isaia
 */
public class SpotyDaw_Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //crear PLaylist
        PlayList pl=new PlayList("peor playlist de la historia");
       
        
        Cancion c1= new Cancion("Malamente","Jaime",60);
        Cancion c2=new Cancion("Desintala","Javi",15);
        
        pl.agregarCancion1(c1);
        pl.agregarCancion2(c2);
        
        
        System.out.println(pl);
        
        
        
        
        
        
    }
    
}
