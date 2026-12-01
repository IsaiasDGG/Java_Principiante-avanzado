/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_09_practica_;

/**
 *
 * @author isaia
 */
public class Personaje {
    //atributos
    //personajes: mayordomo-hall//Ama_de_llaves_dormitorio//sir_despacho//sra_salon//jardinero_terraza//cocinero_cocina
    private String nombre;
    private String ubicacion;
    private boolean culpable;
    //private boolean vivo;
    
    
    //Coonstructor
    
    public Personaje(String nombre, String ubicacion){
        this.nombre=nombre;
        this.ubicacion=ubicacion;
        culpable=false;
    }
    //getter
    public String getNombre(){
        return nombre;
    }
    //setter
    
    public void setCulpable (boolean culpable){
        this.culpable=culpable;
    }
    
    public String hablar(){
        String [] ubicaciones= {"hall","dormitorio","despacho", "salon", "terraza", "cocina"};
        int rand= (int)(Math.random()*6);
        
        if (!culpable){
            return "Me encontraba durante el asesinato en: "+ubicacion;
        }else{
            return "Me encontraba durante el asesinato en: "+ubicaciones[rand];
        }
    }
    
    
    
    
    
    
    
    
    
}
