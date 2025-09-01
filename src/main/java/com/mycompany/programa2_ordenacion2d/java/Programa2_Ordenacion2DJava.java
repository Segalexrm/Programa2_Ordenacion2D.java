/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2_ordenacion2d.java;

/**
 *
 * @author ALEX
 */
import java.util.Arrays;
public class Programa2_Ordenacion2DJava {
  
    public static void main(String[] args) {
      
        int[][] matriz = {{9, 2, 5},{8, 4, 3},{12, 2, 9}};
        
        System.out.println("Matriz original:");
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        
        int filaAOrdenar = 2;
        int[][] matrizCopia = new int[3][3];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                matrizCopia[i][j] = matriz[i][j];
            }
        }
        
        Arrays.sort(matrizCopia[filaAOrdenar]);
        System.out.println("Matriz con la fila " + filaAOrdenar + " ordenada:");
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(matrizCopia[i][j] + " ");
            }
            System.out.println();
        }
    }
}