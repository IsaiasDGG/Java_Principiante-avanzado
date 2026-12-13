/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gonzález_gómez_pract_2_c;
import java.util.Scanner;

/**
 *
 * @author isaia
 */
public class Apartado_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     //solución kiko
        /*
        System.out.println("Caso practico 2\n");
        int cont=1;
        int aux=0;
        int matriz [][]= new int [3][3];
     
        for (int i = 0; i <matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j]=cont-j;
                cont++;
            }
        }
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j]=matriz[i][j]-j;
            }
        }
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j]);
            }
            System.out.println("");
        }
        
        System.out.println("\nFin caso practico 2\n ");
        */
        //apartado 1
        System.out.println("Apartado 1\n\n");
        Scanner sc= new Scanner(System.in);
        
        int respUsuario=0;
        int registros=0;
        int distancia=0;
        
        System.out.println("Llega a la meta");
        do {
            System.out.println("Ingresa avance");
            respUsuario=sc.nextInt();
            registros++;
            if (distancia+respUsuario<=50) {
                distancia+=respUsuario;
                
            }else{
                System.out.println("Supera la meta\nVuelve a intentarlo");
            }
            System.out.println("Kilometros que faltan para legar a la meta: "+(50-distancia));
        } while (distancia!=50);
        
        System.out.println("Felicitaciones has llegado a la meta.\n Total de Registros: "+registros);
        System.out.println("\n\nfin apartado1\n\n");
        
        //inicio apartado 2;
        System.out.println("Apartado 2");
        //Variables
        final double bocadillo=3.25;
        int cantBoca=120;
        int respUsu2;
        double valorFinal;
        
        System.out.println("cuantas unidades desea comprar?");
        respUsu2=sc.nextInt();
        
        if (cantBoca-respUsu2>=0) {
            valorFinal=bocadillo*respUsu2;
            cantBoca-=respUsu2;
            System.out.println("Importe total sin descuento: "+valorFinal);
            
            if (respUsu2>2) {
            valorFinal=(bocadillo*respUsu2)*90/100;
            }
            
            System.out.println("El importe total con el descuento aplicado: "+valorFinal);
            System.out.println("Las unidades restantes en la máquina: "+cantBoca);
        }else{
                System.out.println("no hay suficientes existencias");
            }
        
        System.out.println("\n\nFin apartado 2\n\n");
        
        //apartado3
        System.out.println("apartado 3");
        
        //variables
        int bateria=100;
        int cantMin=0;
        int minComp=0;
        
        do {
            int rand=(int)(Math.random()*11);
            bateria-=rand;
            cantMin++;
            if (bateria-rand<0) {
                minComp=cantMin-1;
                bateria=0;
            }
            
        } while (bateria>0);
        
        System.out.println(" minutos aguantados: "+cantMin);
        System.out.println("Minutos completos registrados antes de agotarse: "+ minComp);
    
            
        System.out.println("\n\nfin apartado 3\n\n");
        
        //apartado 4
        
        System.out.println("Apartado 4");
        
        //Variables
        String piloto;
        int vel;
        int res;
        char categoria;
        
        //nonbre piloto
        do {
            System.out.println("ingresa apodo de piloto");
            
            piloto=sc.nextLine();
            
        } while (piloto.length()<4);
        piloto=piloto.toLowerCase();
        
        //Categoria
        
        System.out.println("ingresa la categoria del piloto\nB=Basica.\nA=Avanzada.\nP=Profesional.");
        categoria=sc.next().charAt(0);
        categoria=Character.toLowerCase(categoria);
        
        switch (categoria){
            case 'b':
                vel=6;
                res=9;
                break;
            case 'a':
                vel=8;
                res=7;             
                break;
            case 'p':
                vel=10;
                res=5;
                break;
            default:
                System.out.println("Has ingresado una categoría no valida.\nSe asigna por defecto categoria basica");
                vel=6;
                res=9;
                break;
        }
        System.out.println("piloto "+piloto+", "+"velocidad="+vel+" resistencia="+res);
        
        
        System.out.println("\n\nFin apartado 4");
        
        
        
        
        ///apartado 5
       
        System.out.println("Apartado 5");
        
        //variables
        
        int [] dias=new int[8];
        int tempC;
       
        //rellenar
        
        for (int i = 0; i < dias.length; i++) {
            System.out.println("Ingresa Temperatura maxima registrada en el día "+(i+1));
            tempC=sc.nextInt();
            dias[i]=tempC;
        }
        
        //calculos solicitados
        double temM;
        double tempTotal=0;
        double tempMax=0;
        double tempMin=0;
        
        for (int i = 0; i < dias.length; i++) {
            tempTotal+=dias[i];
            
            if (i==0) {
                tempMax=dias[i];
                tempMin=dias[i];
            }
            
            if (tempMax<dias[i]) {
                tempMax=dias[i];
            }
            if (tempMin>dias[i]){
                tempMin=dias[i];
            }
            
        }
        temM=tempTotal/dias.length;
        
        System.out.println("temperatura media en 8 días: "+temM);
        System.out.println("Temperatura más alta: "+tempMax);
        System.out.println("Temperatura más baja: "+tempMin);
        
        System.out.println("\n\nfin apartado 5\n\n");
        
        
        System.out.println("apartado 6");
        
        int diasSobreM=0;
        
        for (int i = 0; i < dias.length; i++) {
            if (dias[i]>temM) {
                diasSobreM++;
                
            }
            
            System.out.println("Dias superior a la media: "+diasSobreM);
        }
        
        System.out.println("\n\nFin apartado 6\n\n ");     
    }
}
