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
public class Activitat414 {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        System.out.println("Introdueix un número enter: ");
        int num1=teclat.nextInt();
        System.out.println("Introdueix un altre número enter: ");
        int num2=teclat.nextInt();
        
        String missatge = (num1 > num2) ? "Num1 és major que Num2" : "Num2 és major o igual que Num1";
        System.out.println(missatge);
        
    }
}
