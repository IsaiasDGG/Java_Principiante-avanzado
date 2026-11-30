/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_7_Auto.EJ_8_Votaciones;
import java.util.Arrays;

/**
 *
 * @author isaia
 */
public class Urna {
    //atributo
    private String distrito;
    private Partido[]partidos;
    private int cont;
    
    
    //constructor
    
    public Urna(String distrito){
        this.distrito=distrito;
        partidos=new Partido[10];
        cont=0;
    }
    
    //getter
    
    public String getDistrito(){
        return distrito;
    }
    
    //setter no
    
    
    //votos
    
    public void insertar(Partido partido){
        //opción 1
        //for (int i = 0; i < 10; i++) {
          //  partidos[i]=partido;
        //opción2
            if (cont==10) {
                System.out.println("lleno");
            }else{
                partidos[cont]=partido;
                cont++;
            }
            
        
        }
    
    public int contVotos(String partido){
        int votos=0;
        for (int i = 0; i < partidos.length; i++) {
            if (this.partidos[i].getNombre().equals(partido)) {
                votos++;
            }    
        }
        return votos;
    }
    //ToString manual.

    @Override
    public String toString() {
        
        return "distrito: "+distrito+
                Arrays.toString(partidos);
                
    }
}
    
    
    
    

