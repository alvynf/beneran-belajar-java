package com.MODUL10NIH;

import java.util.Scanner;
public class arraykel3kul15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] bil = new int[20];
        int totalKelipatan3 = 0;

        for (int i = 0; i < 20; i++) {
            System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
            bil[i] = input.nextInt();
        }

        System.out.println("\nIsi array:");
        for (int angka : bil) {
            System.out.print(angka + " ");
            if (angka % 3 == 0 && angka <= 15)
                totalKelipatan3 += angka;
        }
        System.out.println("\nTotal bilangan kelipatan 3 (<= 15) = " + totalKelipatan3);
    }
}