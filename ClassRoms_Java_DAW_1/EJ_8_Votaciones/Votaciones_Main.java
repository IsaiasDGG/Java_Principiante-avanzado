/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ej_7_Auto.EJ_8_Votaciones;
import java.util.Scanner;

/**
 *
 * @author isaia
 */
//más votado


public class Votaciones_Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        //crear partidos
        Partido p1= new Partido("Pisoe","Ferran",116 ,false);
        Partido p2= new Partido("Pipi","Gerona",135 ,true);
        Partido p3=new Partido("Caja","Telaviv",53 ,true );
        Partido p4= new Partido("Frente Vapper","malasaña",11 ,false );
        
        //crear urnas
        Urna u1= new Urna("Palmilla");
        Urna u2=new Urna("Jarazmin");
        
        
        //mostrar partido ganador.
        for (int i = 0; i < 10; i++) {
            System.out.println("Persona: "+i+" vota a:");
            System.out.println("1. Pisoe\n2. Pipi\n3.Caja\n4. Frente Vapper");
            int voto=sc.nextInt();
            
            switch (voto){
                case 1:
                    u1.insertar(p1);
                    break;
                case 2:
                    u1.insertar(p2);
                    break;
                case 3:
                    u1.insertar(p3);
                    break;
                case 4:
                    u1.insertar(p4);
                    break;
                default:
                    System.out.println("opción erronea");
                    i--;
            }
        
        }
        
        for (int i = 0; i < 10; i++) {
            System.out.println("\nPersona: "+i+" vota a:");
            System.out.println("1. Pisoe\n2. Pipi\n3.Caja\n4. Frente Vapper");
            int voto=sc.nextInt();
            
            switch (voto){
                case 1:
                    u2.insertar(p1);
                    break;
                case 2:
                    u2.insertar(p2);
                    break;
                case 3:
                    u2.insertar(p3);
                    break;
                case 4:
                    u2.insertar(p4);
                    break;
                default:
                    System.out.println("opción erronea");
                    i--;
            }
        }
        
        int votosPisoe=u1.contVotos("Pisoe")+u2.contVotos("Pisoe");
        int votosPipi=u1.contVotos("Pipi")+u2.contVotos("Pipi");
        int votosCaja=u1.contVotos("Caja")+u2.contVotos("Caja");
        int votosVapper=u1.contVotos("Frente Vapper")+u2.contVotos("Frente Vapper");
        
        System.out.println("Total votación Pisoe: "+votosPisoe+"\ntotal votación Pipi: "+votosPipi+"\nTotal votación Caja: "+votosCaja+"\nTotal votación Frente Vapper: "+votosVapper);
        System.out.println("Total votos emitidos: "+(votosPisoe+votosPipi+votosCaja+votosVapper));
        
        
        
        
        
        
        
    }
    
}
