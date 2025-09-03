/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa01;

/**
 *
 * @author INSPIRON 15
 */
public class Programa01 {

    public static void main(String[] args) {
       
        int[][] matriz = {
            {2, 4, 6},
            {8, 10, 12},
            {14, 16, 18}
        };

        int valoraencontrar = 16; 

        int[] posicion = buscarValor(matriz, valoraencontrar);

        if (posicion[0] == -1) {
            System.out.println("El valor " + valoraencontrar + " no se encontró en la matriz.");
        } else {
            System.out.println("El valor " + valoraencontrar + " se encontró en la posición: [" 
                + posicion[0] + ", " + posicion[1] + "]");
        }
    }

    
    public static int[] buscarValor(int[][] matriz, int valor) {
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                if (matriz[fila][col] == valor) {
                    return new int[] {fila, col};
                }
            }
        }
        return new int[] {-1, -1};
    }
}
