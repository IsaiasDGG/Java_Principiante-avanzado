/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EJ_2;

/**
 *
 * @author isaia
 */
public class Ej_01_Main_peleas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Jugador p2=new Jugador ("Salva");
        Jugador p1=new Jugador("Jason");
        
        
        p1.mostrar();
        p2.mostrar();
        
        //turno 1
        int aux=0;
        
        do {
        
        aux=p1.pegar();
        p2.reducir(aux);
        
        p2.mostrar();
        
        aux=p2.pegar();
        p1.reducir(aux);
        p1.mostrar();
        
        
        }while(p1.estado&&p2.estado);
        
    }
    
}
