package com.mycompany.division;
import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer número (dividendo): ");
        double num1 = scanner.nextDouble();

        System.out.print("Ingresa el segundo número (divisor): ");
        double num2 = scanner.nextDouble();

        if (num2 == 0) {
            System.out.println("Error: No se puede dividir entre cero.");
        } else {
            double resultado = num1 / num2;
            System.out.println("El resultado de la división es: " + resultado);
        }

        scanner.close();
    }
}


