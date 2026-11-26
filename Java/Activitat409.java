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
public class Activitat409 {
    public static void main(String[] args) {
        double nota;
        System.out.println("¿Qué nota has sacado?");
        Scanner teclat = new Scanner (System.in);
        if(!teclat.hasNextDouble()) {
            System.out.println("ERROR");
        } else {
            nota = teclat.nextDouble();

            if (nota>=0 && nota<3) {
                System.out.println("DEFICIENT");
            } else if (nota>=3 && nota<5) {
                System.out.println("INSUFICIENT");
            } else if (nota>=5 && nota<6) {
                System.out.println("SUFICIENT");
            } else if (nota>=6 && nota<7) {
                System.out.println("BÉ");
            } else if (nota>=7 && nota<9) {
                System.out.println("NOTABLE");
            } else if (nota>=9 && nota<=10) {
                System.out.println("EXCEL·LENT");
            } else {
                System.out.println("Invàlida");
            }
        }
    }
}
