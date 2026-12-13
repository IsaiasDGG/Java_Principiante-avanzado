/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gonzález_gómez_simulacro_pract_3;
import java.util.Scanner;

/**
 *
 * @author isaia
 */
public class Fantasy_Dam_Main {

    /**
     * @param jugadores
     * @param plantilla
     * 
     */
        public static void rellenar(Jugador[]jugadores,Jugador[] plantilla){
            
            int rand;
            int controlArq=0;
            int controlDef=0;
            int controlCent=0;
            int controlDel=0;
        
            for (int i = 0; i < plantilla.length; i++) {
                //asegurar de que se agrega el jugador
                do{
                    do {
                        rand=(int)(Math.random()*22);
                    } while (jugadores[rand] == null);
                    
                        //ingresos con control de cantidad
                    if (jugadores[rand].getPosicion().equals("Arquero")&&controlArq<3) {
                        plantilla[i]=jugadores[rand];
                        jugadores[rand]=null;
                        controlArq=controlArq+1;
                
                    }else if (jugadores[rand].getPosicion().equals("Defensa")&&controlDef<7) {
                        plantilla[i]=jugadores[rand];
                        jugadores[rand]=null;
                        controlDef=controlDef+1;
                
                    }else if (jugadores[rand].getPosicion().equals("Centrocampista")&&controlCent<7) {
                        plantilla[i]=jugadores[rand];
                        jugadores[rand]=null;
                        controlCent=controlCent+1;
                
                    }else if (jugadores[rand].getPosicion().equals("Delanteros")&& controlDel<6) {
                        plantilla[i]=jugadores[rand];
                        jugadores[rand]=null;
                        controlDel=controlDel+1;
                    }
                    
                }while(plantilla[i]==null);
            
            }
        }
        
        public static void mostrar(Jugador[]plantilla){
            
            for (int i = 0; i < plantilla.length; i++) {
                if (plantilla[i]==null) {
                    continue;
                }
                System.out.println("pos "+i+" "+plantilla[i]+" .-");
            }
            
        }
        
        public static void menu(){
            System.out.println("\n1. Mostrar plantilla.\n2. Cambiar jugador.\n3. Valor del Equipo.\n4. Salir.");
        }
        
        //valor equipo
        public static double valorEquipo(Jugador[]plantilla){
            double totalV=0.0;
            
            for (int i = 0; i < plantilla.length; i++) {
                totalV+=plantilla[i].getPrecio();
            }
            
            return totalV; 
        }
    
        //cambiar jugador
        public static void cambiarJugador(Jugador[]jugadores,Jugador[]plantilla, int posJ,int posP ){
            //guardar jugador plantilla
            Jugador aux=plantilla[posP];
            //ingreso jugador libre a plantilla
            plantilla[posP]=jugadores[posJ];
            //ingreso de jugador guardado a jugadores libres
            jugadores[posJ]=aux;
        }
        //Cambiar jugador Limitado
        public static void cambiarJugadorLimit(Jugador[]jugadores,Jugador[]plantilla, int posJ,int posP ){
            //control
            int []controlJ=controlJugadores(plantilla);
            String posicion;
            boolean error=false;
            
            //control de posiciones nulls o erroneas
            if (posJ<0||posJ>=22||jugadores[posJ]==null|| posP>10|| posP<0){
                posicion="-1";
            }else{
                posicion=jugadores[posJ].getPosicion();
            }
            
            
            
            //actualizacion de plantilla con limites.
            switch (posicion){
                case "Arquero":
                    if (controlJ[0]<2||plantilla[posP].getPosicion().equals("Arquero")){
                        cambiarJugador(jugadores,plantilla,posJ,posP);
                    }else{
                        error=true;
                    }
                    break;
                case "Defensa":
                    if (controlJ[1]<6||plantilla[posP].getPosicion().equals("Defensa")){
                        cambiarJugador(jugadores,plantilla,posJ,posP);
                    }else{
                        error=true;
                    }
                    break;
                case "Centrocampista":
                    if (controlJ[2]<6||plantilla[posP].getPosicion().equals("Centrocampista")){
                        cambiarJugador(jugadores,plantilla,posJ,posP);
                    }else{
                        error=true;
                    }
                    break;
                case "Delantero":
                    if (controlJ[3]<5||plantilla[posP].getPosicion().equals("Delantero")){
                        cambiarJugador(jugadores,plantilla,posJ,posP);
                    }else{
                        error=true;
                    }
                    break;
                default:
                    System.out.println("No se puede realizar el cambio, porque no se encontraron 1 o más jugadores en las posiciones indicadas");;
                    break;
            }
            if (error) {
                System.out.println("No se puede realizar el cambio, por haber superado el limite permitido para es posición");
                System.out.println("Los limites son:\nArquero = 2\nDefensa = 6\nCentrocampista = 6\nDelantero = 5\n");
            }
           
        }
        //control
        public static int[] controlJugadores(Jugador[]plantilla){
            //array control
            int []controlJugadores=new int[4];
            /*
            0 arquero
            1 defensa
            2 centrocampista
            3 delantero
            */
            int controlArq=0;
            int controlDef=0;
            int controlCent=0;
            int controlDel=0;
            
            //actualizar controles.
            for (int i = 0; i < plantilla.length; i++) {
                if (plantilla[i].getPosicion().equals("Arquero")) {
                    controlArq=controlArq+1;
                
                }else if (plantilla[i].getPosicion().equals("Defensa")) {
                    controlDef=controlDef+1;
                
                }else if (plantilla[i].getPosicion().equals("Centrocampista")) {
                    controlCent=controlCent+1;
                
                }else{ //delantero
                    controlDel=controlDel+1;
                }
            }
            //rellenar array
            controlJugadores[0]=controlArq;
            controlJugadores[1]=controlDef;
            controlJugadores[2]=controlCent;
            controlJugadores[3]=controlDel;
            
            return controlJugadores;
        }
    //main
    public static void main(String[] args) {
        //scanner
        Scanner sc=new Scanner(System.in);
        
        //Jugadores
        //defensas
        Jugador j1=new Jugador("MarioP","Defensa", 10);
        Jugador j2=new Jugador("JoseRG","Defensa",11);
        Jugador j3=new Jugador("LennonJ","Defensa", 10);
        Jugador j4=new Jugador("LarsS","Defensa",9);
        Jugador j22=new Jugador("Anakin","Defensa",11);
        
        //arqueros
        Jugador j5=new Jugador("Paxito", "arquero", 15);
        Jugador j6=new Jugador("ViejoSabroso","arquero",20);
        Jugador j21=new Jugador("Luufy","arquero",18);
        
        //Centrocampistas
        Jugador j7=new Jugador("CarlosJr","Centrocampista",12);
        Jugador j8=new Jugador("JavierEr","Centrocampista",13);
        Jugador j9=new Jugador("JaimeElGrande","Centrocampista",15);
        Jugador j10=new Jugador("DavidTheLion","Centrocampista",15);
        Jugador j11=new Jugador("DavidMaw","Centrocampista",18);
        Jugador j12=new Jugador("FranAzucar","Centrocampista",17);
        Jugador j13=new Jugador("ErNinoFran","Centrocampista",15);
        Jugador j14=new Jugador("AndreE","Centrocampista",14);
        Jugador j15=new Jugador("JockerJr","Centrocampista",18);
        
        //Delanteros
        Jugador j16=new Jugador("AlvaroM","Delantero",20);
        Jugador j17=new Jugador("MonteiroA","Delantero",22);
        Jugador j18=new Jugador("MarioMario","Delantero",20);
        Jugador j19=new Jugador("PrimoooM","Delantero",23);
        Jugador j20=new Jugador("KikoDestroyer","Delantero",25);
        
        
        //Plantilla Jugadores  +platilla jugador (array).
        Jugador [] jugadores={j1,j2,j3,j4,j5,j6,j7,j8,j9,j10,j11,j12,j13,j14,j15,j16,j17,j18,j19,j20,j21,j22};
        Jugador [] plantilla=new Jugador[11];
        rellenar(jugadores,plantilla);
        
        
        //juego
        System.out.println("Bienvenido al Fantasy DAM/DAW");
        System.out.println("\nTe compartimos tu plantilla inicial:\n");
        mostrar(plantilla);
        
        //menu
        //variable respuesta de usuario.
        int respM;
        int posJ;
        int posP;
        
        do {
            System.out.println("\nEscoge una opción del menú:");
            menu();
            respM= sc.nextInt();
            
            switch (respM){
                case 1: //mostrar planilla
                    System.out.println("Plantilla:\n");
                    mostrar(plantilla);
                    break;
                case 2: //cambiar jugador
                    System.out.println("\nJugadores disponibles\n");
                    mostrar(jugadores);
                    System.out.println("\nJugadores en Plantilla\n");
                    mostrar(plantilla);
                    System.out.println("\nElige la pos del jugador que quieres cambiar de los disponibles:\n");
                    posJ=sc.nextInt();
                    System.out.println("\nElige la pos del jugador que quieres cambiar de tu plantilla:\n");
                    posP=sc.nextInt();
                    
                    cambiarJugadorLimit(jugadores,plantilla,posJ,posP);
                    
                    break;
                case 3: //Valor del Equipo
                    System.out.println("\nEl valor total del equipo es:\n"+valorEquipo(plantilla));
                    break;
                case 4://Salir
                    System.out.println("Saliendo del Fantasy DAM/DAW, vuelve pronto.");
                    break;
                default:
                    System.out.println("opcion no encontrada");
                        
            }
            
            
        } while (respM!=4);
        
    }
    
}
