/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EJ_1;

/**
 *
 * @author isaia
 */
public class Ej_01_Prueba_Cuentas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cuenta usuario1=new Cuenta();
        Cuenta usuario2=new Cuenta("Jaime","X123943Z");
        
        usuario1.nombre="Monteiro";
        usuario1.mostrar();
        usuario2.mostrar();
        
        usuario1.ingresar(11);
        
        usuario2.ingresar(1000);
        usuario1.mostrar();
        usuario2.mostrar();
        
        
        usuario1.ingresar(23);
        usuario2.sacar(200);
        usuario1.mostrar();
        usuario2.mostrar();
    }
    
}
