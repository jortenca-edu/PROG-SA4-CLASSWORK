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
public class Activitat415 {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        System.out.print("Insereix nom: ");
        String nom = teclat.nextLine();
        System.out.print("Insereix edat: ");
        int edat = teclat.nextInt();
        
        //calculem quota
        double quota = 500.0;
        if (edat >= 65)
            quota -= quota * 0.45;
        else if (edat < 18)
            quota -= quota * 0.25;
        
        //imprimim resultat
        System.out.printf("%s, has de pagar %.1f euros.\n", nom, quota);
    }
}
