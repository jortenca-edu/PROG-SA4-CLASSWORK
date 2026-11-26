/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog.sa4.classwork;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Activitat408 {
    public static void main(String[] args) {
        System.out.println("Di-me un numero: ");
        Scanner teclat = new Scanner(System.in);
        
        int num = teclat.nextInt();
        
        if (num == 0) {
            System.out.println("El teu número és 0 (parell).");
        } else {
            if (num > 0) {
                System.out.println("El número "+num+" és possitiu");
            } else {
                System.out.println("El número "+num+" és negatiu");
            }
            if (num % 2 == 0) {
                System.out.println("El número "+num+" és parell");
            } else {
                System.out.println("El número "+num+" és senar");
            }
        }
        
    }
}
