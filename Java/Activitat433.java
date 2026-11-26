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
public class Activitat433 {
    
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        int n,i;
        
        System.out.print("Escriu un enter: ");
        if(!teclat.hasNextInt()) {
            teclat.close();
            System.exit(0);
        }
        n = teclat.nextInt();
        if(n<1 || n>10) {
            teclat.close();
            System.exit(0);
        }
        teclat.close();

        System.out.printf("Taula del %d\n", n);
        System.out.println("------------");
         
        //i=1;
        //do {
        for (i=1;i<=10;i++) {    
            System.out.printf("%d * %d = %d\n",n,i,n*i);
        }    
        //    i++;
        //} while (i<=10);
    }
    
}
