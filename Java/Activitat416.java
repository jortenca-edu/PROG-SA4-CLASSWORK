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
public class Activitat416 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        sb.append("Quin tipus de rebuig necessites tirar?\n");
        sb.append("1. Plàstic\n");
        sb.append("2. Orgànic\n");
        sb.append("3. Paper\n");
        sb.append("4. Cartró\n");
        sb.append("5. Altre\n");
        sb.append("Tria una opció[1-5]:");
        System.out.println(sb);
        
        Scanner teclat = new Scanner(System.in);
        
        //control d'errors
        if (!teclat.hasNextInt()) {
            System.out.println ("Hauries d'haver introduït un enter");
            teclat.close();
            System.exit(0);
        }
        
        int opcio = teclat.nextInt();
        String contenedor;
        switch (opcio) {
            case 1   -> contenedor = "groc";
            case 2   -> contenedor = "marró";
            case 3,4 -> contenedor = "blau";
            case 5   -> contenedor = "gris";
            default  -> contenedor = "INVÀLID";
        }
        System.out.printf("\nHas de llençar-lo al contenidor %s\n",contenedor);
        teclat.close();
    }
}
