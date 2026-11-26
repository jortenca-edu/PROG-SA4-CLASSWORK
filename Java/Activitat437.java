/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog.sa4.classwork;

/**
 *
 * @author Usuario
 */
public class Activitat437 {
    
    static final int TIRADAS = 10000000;
    
    public static void main(String[] args) {
        int cara=0;
        int cruz=0;
        
        for(int i=1; i<=TIRADAS; i++) {
            int moneda = (int) (Math.random()*2 +1);
            
            if(moneda==1) cara++;
            else cruz++;
        }
        System.out.printf("Número de tirades: %d\n",TIRADAS);
        System.out.printf("----------------------------\n");
        System.out.printf("Número de cares:   %d\n",cara);
        System.out.printf("Número de creus:   %d\n",cruz);
    }
    
}
