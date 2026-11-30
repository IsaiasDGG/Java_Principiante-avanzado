/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_7_Auto;

/**
 *
 * @author isaia
 */
public class Motor {
    //atributos-campos
    private String marca;
    private int cilindrade;
    
    //constructor
    
    public Motor(String marca, int cilindrade){
        this.marca=marca;
        this.cilindrade=cilindrade;
        
    }
    
    //acciones
    
    //Getter
    
    public String getMarca(){
        return marca;
    }
    public int getCilindrade(){
        return cilindrade;
    }
    
    
    //Setter
    
    public void setMarca(String marca){
        this.marca=marca;
    }
    public void setcilindrade(int cc){
        cilindrade=cc;
    }
    
    //tostring

    @Override
    public String toString() {
        return "Motor{" + "marca=" + marca + ", cilindrade=" + cilindrade + '}';
    }
    
    
    
    
    
}
