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
public class Activitat430 {
    
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        int num;
        
        do {
            System.out.print("Introduce un número: ");
            num = teclat.nextInt();
            System.out.println(num);
        } while (!(num == 10));
        teclat.close();
    }
    
}
