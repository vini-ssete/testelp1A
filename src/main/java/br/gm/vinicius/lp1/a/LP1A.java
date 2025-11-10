/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.gm.vinicius.lp1.a;
import java.util.Scanner;

/**
 *
 * @author DIGM1A
 */
public class LP1A {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double grausCelsius;
        double grausF;
        
        System.out.print("Informe o valor em graus Celsius: ");
        grausCelsius = teclado.nextDouble();
        
        grausF = (9 * grausCelsius + 160) /5;
        
         System.out.printf("Graus Fahrenheit: %.2f\n", grausF);
                
       }
}
