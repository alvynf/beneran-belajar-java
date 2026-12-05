package com.MODUL10NIH;

import java.util.Scanner;
public class arrayjumlahganjilinputanuser {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        System.out.print("Masukkan banyaknya bilangan: ");
        int n = input.nextInt();

        int[] bil = new int[n];
        int jumlahGanjil = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
            bil[i] = input.nextInt();
        }
        System.out.println("\nIsi array:");
        for (int angka : bil) {
            System.out.print(angka + " ");
            if (angka % 2 != 0)
                jumlahGanjil++;
        }
        System.out.println("\nJumlah bilangan ganjil = " + jumlahGanjil);
    }
}