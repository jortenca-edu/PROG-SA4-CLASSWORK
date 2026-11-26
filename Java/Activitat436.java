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
public class Activitat436 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        
        for(int i=1; i<=10; i++){
            System.out.printf("(%d/10) Di-me un número: ",i);
            num = sc.nextInt();
            if(num == 100) continue;
            if(num == 0) break;
            if(num % 2 == 0) System.out.printf("%d és PARELL\n", num);
            else System.out.printf("%d és IMPARELL\n", num);
            if(num % 5 == 0) System.out.printf("%d és MÚLTIPLE DE 5\n", num);
        }
        sc.close();
    }
    
}
