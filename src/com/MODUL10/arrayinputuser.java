package com.MODUL10;

import java.util.Scanner;

public class arrayinputuser {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int bilangan[] = new int[4];
        int i, j;
        for (i = 0; i <= 3; i++) {
            System.out.print("Silakan masukan bilangan = ");
            bilangan[i] = masuk.nextInt();

        }
        System.out.println();
        // untuk menampilkan array
        for (j = 0; j <= 3; j++) {
            System.out.println("Bilangan yang anda masukan" + " " + bilangan[j]);
        }
    }
}