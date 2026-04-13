/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica3_POO;

import java.util.Scanner;

/**
 *
 * @author Maycol Martinez
 */
public class practica3_POO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
    int n;
    System.out.println("Ingrese la cantidad de numeros que desee sumar: ");
    n = sc.nextInt();
    int vector[] = new int[n];
    for(int i = 0; i < n ; i++){
        System.out.println("Ingrese numero " + (i+1) + ": ");
        vector[i]=sc.nextInt();
    }
    
}
}