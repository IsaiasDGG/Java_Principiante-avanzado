/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ej_09_practica_;
import java.util.Scanner;

/**
 *
 * @author isaia
 */

public class Juego_Main {

    /**
     * @param args the command line arguments
     */
    
    //menu
        
    public static void mostrar(Personaje[] personajes){
        
        
        for (int i = 0; i < personajes.length; i++) {
            if (personajes[i]==null) {
                continue;
            }else{
                System.out.println((i+1)+"."+personajes[i].getNombre());
                
            }
        }
        
        
    }
    
    public static void main(String[] args) {
        //variables (6 personajes en un array)
        ////personajes: mayordomo-hall//Ama_de_llaves_dormitorio//sir_despacho//sra_salon//jardinero_terraza//cocinero_cocina
        Scanner sc=new Scanner(System.in);
        Personaje p1=new Personaje ("Mayordomo","Hall");
        Personaje p2= new Personaje ("Ama_de_llaves","dormitorio");
        Personaje p3= new Personaje ("Sr.", "despacho");
        Personaje p4= new Personaje ("Sra.", "salon");
        Personaje p5=new Personaje ("Jardinero","terraza");
        Personaje p6= new Personaje ("Cocinero", "cocina");
        
        Personaje[] personajes={p1,p2,p3,p4,p5,p6};
        
        int rand=(int)(Math.random()*6);
        int rand2;
        personajes[rand].setCulpable(true);//asesino
        
        int resp;
        int menu;
        int turno=0;
        boolean salir=false;
        //inicio del juego.e
        
        System.out.println("Bienvenido al juego de CluedoNova");
        
        do{
            System.out.println("Sabes quien es el personaje? 1.si 2.no");
            resp=sc.nextInt();
            if (resp==1) {
                System.out.println("adivina el culpable");
                mostrar(personajes);
                menu=sc.nextInt();//////
                if (menu==rand) {
                    System.out.println("has ganado");
                    salir=true;
                }else{
                    System.out.println("has perdido");
                    salir=true;
                }
                
            }else if (resp==2){
                System.out.println("con quién quieres hablar");
                mostrar(personajes);
                menu=sc.nextInt();
                
                System.out.println(personajes[menu-1].hablar());
                do{
                    rand2=(int)(Math.random()*6);
                }while(personajes[rand2]==null||rand2==rand);
                personajes[rand2]=null;
                
            }
            
            
            
            turno++;
        }while(turno<5&&!salir);
        
    }
    
}
