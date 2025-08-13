/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interprac2;

import java.util.Scanner;

/**
 *
 * @author mk
 */

public class InterPrac2 {
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\nQue operacion desea realizar");
            System.out.println("[1] Sumar 2 numeros");
            System.out.println("[2] Restar 2 numeros");
            System.out.println("[3] Concatenar 2 cadenas");
            System.out.println("[4] Generar RFC");
            System.out.println("[5] Salir");
            System.out.print("Que opcion deseas? : ");
            opcion = sc.nextInt();
            sc.nextLine(); 
            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingresa el primer numero: ");
                    double num1 = sc.nextDouble();
                    System.out.print("Ingresa el segundo numero: ");
                    double num2 = sc.nextDouble();
                    System.out.println("Resultado: " + (num1 + num2));
                }
                case 2 -> {
                    System.out.print("Ingresa el primer numero: ");
                    double num1 = sc.nextDouble();
                    System.out.print("Ingresa el segundo numero: ");
                    double num2 = sc.nextDouble();
                    System.out.println("Resultado: " + (num1 - num2));
                }
                case 3 -> {
                    System.out.print("Ingresa la primera cadena: ");
                    String cad1 = sc.nextLine();
                    System.out.print("Ingresa la segunda cadena: ");
                    String cad2 = sc.nextLine();
                    System.out.println("Concatenacion: " + cad1 + cad2);
                }
                case 4 -> {
                    System.out.print("Apellido paterno: ");
                    String apPat = sc.nextLine().toUpperCase();
                    System.out.print("Apellido materno: ");
                    String apMat = sc.nextLine().toUpperCase();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine().toUpperCase();
                    System.out.print("Fecha de nacimiento (AAAA-MM-DD): ");
                    String fecha = sc.nextLine();
                    
                    String anio = fecha.substring(2, 4);
                    String mes = fecha.substring(5, 7);
                    String dia = fecha.substring(8, 10);
                    
                    String rfc = apPat.charAt(0) + 
                                 (apPat.length() > 1 ? String.valueOf(apPat.charAt(1)) : "X") +
                                 (apMat.isEmpty() ? "X" : String.valueOf(apMat.charAt(0))) +
                                 nombre.charAt(0) +
                                 anio + mes + dia;
                    System.out.println("RFC generado: " + rfc);
                }
                case 5 -> System.out.println("Saliendo...");
                default -> {
                    if (opcion < 1 || opcion > 5)
                        System.out.println("Opcion invalida");
                }
            }
        } while (opcion != 5);
        
        sc.close();
    }
}
