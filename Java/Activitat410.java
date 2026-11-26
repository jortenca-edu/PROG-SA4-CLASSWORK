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
public class Activitat410 {
    public static void main(String[] args) {
        int nota;
        System.out.println("¿Qué nota has sacado?");
        Scanner teclat = new Scanner (System.in);
        if(!teclat.hasNextInt()) {
            System.out.println("ERROR");
        } else {
            nota = teclat.nextInt();

            switch (nota) {
                case 0:
                case 1:
                case 2:
                    System.out.println("DEFICIENT");
                    break;
                case 3:
                case 4:
                    System.out.println("INSUFICIENT");
                    break;
                case 5:
                    System.out.println("SUFICIENT");
                    break;
                case 6:
                    System.out.println("BÉ");
                    break;
                case 7:
                case 8:
                    System.out.println("NOTABLE");
                    break;
                case 9:
                case 10:
                    System.out.println("EXCEL·LENT");
                    break;
                default:
                    System.out.println("Invàlid");
            }
        }
    }
}
