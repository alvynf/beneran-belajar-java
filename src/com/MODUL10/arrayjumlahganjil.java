package com.MODUL10;

import java.util.Scanner;

public class arrayjumlahganjil {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int[] bil = new int[10];
        int jumlahganjil = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Masukan bilangan ke-" + (i + 1) + "= ");
            bil[i] = masuk.nextInt();
        }
        System.out.println("\nIsi array = ");
        for (int angka : bil) {
            System.out.print(angka + " ");
            if (angka % 2 != 0)
                jumlahganjil++;
        }
        System.out.println("\nJumlah bilangan ganjil = " + jumlahganjil);
    }
}