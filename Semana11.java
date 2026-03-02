package com.mycompany.semana11;

import java.util.Scanner; // El import va aquí, fuera de todo.

public class Semana11 {

    public static void main(String[] args) {
        // Inicializamos la matriz y el escáner
        int[][] matriz = new int[5][5];
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== Ingrese los valores para la matriz 5x5 ===\n");

        // Bucle para pedir los datos
        for (int fila = 0; fila < 5; fila++) {
            for (int columna = 0; columna < 5; columna++) {
                System.out.print("➤ Valor en [" + (fila + 1) + "][" + (columna + 1) + "]: ");
                matriz[fila][columna] = teclado.nextInt();
            }
            System.out.println("---------------------------------");
        }

        // Bucle para mostrar la tabla organizada
        System.out.println("\nMATRIZ RESULTANTE:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("%4d\t", matriz[i][j]);
            }
            System.out.println(); // Salto de línea
        }
        
        teclado.close();
    }
}