/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gonzález_gómez_pract_3_simulacro;
import java.util.Scanner;

/**
 *
 * @author isaia
 */
public class Simulador_Main {

    /**
     * @param args the command line arguments
     */
    
    //menu
    public static void menu(){
        System.out.println("\n1.- Mostrar estado de todas las creaturas\n2.- Interactuar con una creatura\n3.- Dejar pasar el tiempo\n4.- Salir");
    }
    
    //mostrar
    public static void mostrar(Tamagochi[] granja){
        for (int i = 0; i < granja.length; i++) {
            if (granja[i].isVivo()) {
                System.out.println(granja[i]);
            }
        }
    }
    //Mostar 2
    public static void mostrarCreaturas(Tamagochi[]granja){
        for (int i = 0; i < granja.length; i++) {
            if (granja[i].isVivo()){
                System.out.println("\n"+(i+1)+granja[i].getNombre());
            }
        }
    }
    //interactuar
    public static void interactuar(Tamagochi[] granja, int pos,Scanner sc){
        pos-=1;
        char resp;
        char mayus;
        do {
            System.out.println("Has elegido a: "+granja[pos].getNombre()+"\n¿Qué quieres hacer?\nA. Alimentar\nB. Jugar\nC. Dormir");
            resp=sc.next().charAt(0);
            mayus=Character.toUpperCase(resp);
        
            switch  (mayus){
                case 'A':
                    granja[pos].alimentar();
                    granja[pos].comprobarVida();
                    break;
                case 'B':
                    granja[pos].jugar();
                    granja[pos].comprobarVida();
                    break;
                case 'C':
                    granja[pos].dormir();
                    granja[pos].comprobarVida();
                    break;
                default:
                    System.out.println("opción equivocada\n");
            
            }
        } while (mayus!='A'&&mayus!='B'&&mayus!='C');
        
        
    }
    //Tiempo
    public static void tiempo(Tamagochi[] granja){
        for (int i = 0; i <granja.length; i++) {
            granja[i].pasarTiempo();
            granja[i].comprobarVida();
        }
    }
    
    public static void main(String[] args) {
        //variables.
        Scanner sc=new Scanner(System.in);
        int respMenu;
        int respInte;
        boolean salir=false;
        //nacimiento de las creaturas
        Tamagochi t1=new Tamagochi ("David");
        Tamagochi t2=new Tamagochi ("javi");
        Tamagochi t3=new Tamagochi ("Jaime");
        Tamagochi t4=new Tamagochi ("Mario");
        Tamagochi t5=new Tamagochi("Monteiiiiro!!!") ;
        
        //nacimiento de la granja "1B.DAW"
        Tamagochi [] granja={t1,t2,t3,t4,t5};
        
        //juego
        System.out.println("Bienvenido a la Granja del 1B-DAW");
        do {
            menu();
            respMenu=sc.nextInt();
            switch  (respMenu){
                case 1:
                    mostrar(granja);
                    break;
                case 2:
                    System.out.println("\nEscoge la creatura con la que quieres interactuar");
                    mostrarCreaturas(granja);
                    respInte=sc.nextInt();
                    interactuar(granja,respInte,sc);
                    break;
                case 3:
                    System.out.println("\nPasando el tiempo");
                    tiempo(granja);
                    break;
                case 4:
                    System.out.println("saliendo");
                    break;
                default:
                        
                    break;
            }
        salir=granja[0].isVivo()==false&&granja[1].isVivo()==false&&granja[2].isVivo()==false&&granja[3].isVivo()==false&&granja[4].isVivo()==false;
                
        } while (!salir&&respMenu!=4);
        
        
        
    }
    
}
