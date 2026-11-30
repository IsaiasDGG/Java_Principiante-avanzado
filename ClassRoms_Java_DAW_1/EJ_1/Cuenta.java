/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EJ_1;

/**
 *
 * @author isaia
 */
public class Cuenta {
    String nombre;
    String dni;
    int saldo=-50;

//constructor
    public Cuenta(){
        
    }
    public Cuenta(String nombre, String dni){
        this.nombre=nombre;
        this.dni=dni;
        //saldo=-50;
    }
    
    
    //acciones
    
    //ingresar saldo
    public void ingresar(int saldo){
        this.saldo+=saldo;
    }
    //sacar saldo
    public void sacar(int saldo){
        this.saldo-=saldo;
    }
    //mostrar toda la info
    public void mostrar(){
        System.out.println("\nnombre: "+nombre+"\ndni: "+this.dni+"\nsaldo: "+saldo);
    }
    




    
}


