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
public class Activitat411 {
    public static void main(String[] args) {
        int nota;
        System.out.println("¿Qué nota has sacado?");
        Scanner teclat = new Scanner (System.in);
        if(!teclat.hasNextInt()) {
            System.out.println("ERROR");
        } else {
            nota = teclat.nextInt();

            switch (nota) {
                case 0,1,2 -> System.out.println("DEFICIENT");
                case 3,4   -> System.out.println("INSUFICIENT");
                case 5     -> System.out.println("SUFICIENT");
                case 6     -> System.out.println("BÉ");
                case 7,8   -> System.out.println("NOTABLE");
                case 9,10  -> System.out.println("EXCEL·LENT");
                default    -> System.out.println("Invàlid");
            }
        }
    }
}
