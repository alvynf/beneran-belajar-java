package com.MODUL11;

import java.util.Scanner;

public class array2dimensi1 {
    public static void main(String[] args) {
        int b = 3;
        int d = 3;
        System.out.println("Masukan nilai matriks = ");
        int[][] matriks1 = new int[b][d];
        for (int i = 0; i < b; i++) {
            for (int j = 0; j < d; j++) {
                matriks1[i][j] = input();
            }
        }
        for (int i = 0; i < b; i++) {
            for (int j = 0; j < d; j++) {
                System.out.print(matriks1[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int input() {
        Scanner a = new Scanner(System.in);
        int b = a.nextInt();
        return b;
    }
}