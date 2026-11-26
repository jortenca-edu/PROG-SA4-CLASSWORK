/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog.sa4.classwork;

/**
 *
 * @author Usuario
 */
public class Activitat434 {

    public static void main(String[] args) {

        int comptadorParells = 0;
        int comptadorImparells = 0;

        System.out.println("Números parells de l'1 al 100:");

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                //ES PAR
                comptadorParells++;
                //Lo imprimo
                System.out.print(i + " ");
            }
            if (i % 5 == 0 && i % 2 != 0) {
                //ES IMPAR Y MULT DE 5
                comptadorImparells++;
            }
        }
        System.out.println();
        System.out.printf("Hi ha %d números parells.\n",comptadorParells);
        System.out.printf("Hi ha %d múltiples de 5 que són imparells.\n",comptadorImparells);
    }
}