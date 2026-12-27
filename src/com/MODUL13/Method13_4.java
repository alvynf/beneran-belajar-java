package com.MODUL13;

import java.util.Scanner;

public class Method13_4 {
    public static double hitungRataRata(int[] x) {
        int jum = 0;
        for (int i = 0; i < x.length; i++) {
            jum += x[i];
        }
        return (double) jum / x.length;
    }

    public static void main(String[] args) {
        int[] data = new int[10];
        Scanner scan = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            System.out.print("Masukkan data ke-" + (i + 1) + ": ");
            data[i] = scan.nextInt();
        }

        double rata = hitungRataRata(data);
        System.out.println("Rata-rata data = " + rata);
    }
}
