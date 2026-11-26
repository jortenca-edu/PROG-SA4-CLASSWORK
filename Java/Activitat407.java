/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prog.sa4.classwork;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Activitat407 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Quina edat tens?");
        Scanner teclat = new Scanner(System.in);
        
        int edat = teclat.nextInt();
        
        if(edat < 18) {
            System.out.println("Eres menor d'edat.");
        } else {
            System.out.println("Eres major d'edat.");
        }
    }
    
}
