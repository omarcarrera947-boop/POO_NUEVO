/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica2_POO;

import java.util.Scanner;

/**
 *
 * @author Maycol Martinez
 */
public class practica2_POO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      Scanner sc = new Scanner(System.in);  
int a,b,c;      
      System.out.println("Ingresa primer numero: ");
      a = sc.nextInt();
      System.out.print("Ingresa segundo numero: ");
      b = sc.nextInt();
      c = a+b;
      System.out.print("El resultado de la suma es: " + c);
    }
    
}
