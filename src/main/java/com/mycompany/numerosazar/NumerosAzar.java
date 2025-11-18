package com.mycompany.numerosazar;

import java.util.Random;

public class NumerosAzar {
    
    public static void main(String[] args) {
        
        int[] numeros = new int[10]; 
        Random random = new Random();
        
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100) + 1;
        }
        
        System.out.println("Lista de números generados:");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println("\n-------------------------------");
        
        int suma = 0;
        int pares = 0;
        int primos = 0;
        int mayor = numeros[0];
        int menor = numeros[0];
        
        for (int num : numeros) {
            suma += num;
            
            if (num % 2 == 0) {
                pares++;
            }
            
            if (esPrimo(num)) {
                primos++;
            }
            
            if (num > mayor) {
                mayor = num;
            }
            if (num < menor) {
                menor = num;
            }
        }
        
        double promedio = (double) suma / numeros.length;
        
        System.out.println("Promedio: " + promedio);
        System.out.println("Cantidad de números primos: " + primos);
        System.out.println("Cantidad de números pares: " + pares);
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
    }
    
    public static boolean esPrimo(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}