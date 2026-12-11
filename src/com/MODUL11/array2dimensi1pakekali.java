package com.MODUL11;

import java.util.Scanner;

public class array2dimensi1pakekali {
    public static void main(String[] args) {
        int b = 3;
        int d = 3;
        System.out.println("Masukan nilai matriks 1 = ");
        int[][] matriks1 = new int[b][d];
        for (int i = 0; i < b; i++) {
            for (int j = 0; j < d; j++) {
                matriks1[i][j] = input();
            }
        }
        System.out.println("\nMasukan nilai matriks 2 = ");
        int[][] matriks2 = new int[b][d];
        for (int i = 0; i < b; i++) {
            for (int j = 0; j < d; j++) {
                matriks2[i][j] = input();
            }
        }

        System.out.println("\nNilai matriks 1 = ");
        for (int i = 0; i < b; i++) {
            for (int j = 0; j < d; j++) {
                System.out.print(matriks1[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nNilai matriks 2 = ");
        for (int i = 0; i < b; i++) {
            for (int j = 0; j < d; j++) {
                System.out.print(matriks2[i][j] + " ");
            }
            System.out.println();
        }
        int[][] hasil = new int[b][d];
        for (int i = 0; i < b; i++) {
            for (int j = 0; j < d; j++) {
                for (int k = 0; k < d; k++) {
                    hasil[i][j] += matriks1[i][k] * matriks2[k][j];
                }
            }
        }
        System.out.println("\nHasil Perkalian Matriks = ");
        for (int i = 0; i < b; i++) {
            for (int j = 0; j < d; j++) {
                System.out.print(hasil[i][j] + " ");
            }
            System.out.println();
        }
    }

    static Scanner a = new Scanner(System.in);

    static int input() {
        return a.nextInt();
    }
}