/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ej_5_Juego_Prueba;

/**
 *
 * @author isaia
 */
public class Jugador {
    //atributo
    
    private String nickName;
    private Persona p;
    
    
    //constructor
    
    public Jugador (String nickName, Persona p){
        this.nickName=nickName;
        this.p=p;
        
    }
    //constructor copia
    
    public Jugador(Jugador j){
        nickName=j.nickName;
        p=j.p;
        
    }
    //getter y setter / acciones.
    
    public String getNickname(){
        return nickName;
    }
    public Persona getP(){
        return p;
    }
    
    //setter
    public void setNickName(String nick){
        nickName=nick;
    }
    
    public void setP(Persona p){
        this.p=p;
    }
    
    
    
    //toString

    @Override
    public String toString() {
        return "Jugador{" + "nickName=" + nickName + ", p=" + p + '}';
    }
    
}
