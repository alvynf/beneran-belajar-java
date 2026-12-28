package com.MODUL13;

import java.util.Scanner;

public class Tugas13_1 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);

        System.out.print("Masukkan bilangan desimal pertama: ");
        double a = masuk.nextDouble();
        System.out.print("Masukkan bilangan desimal kedua  : ");
        double b = masuk.nextDouble();

        // 1. Math.round() - fugsinya membulatkan ke bilangan bulat terdekat
        long bulatA = Math.round(a);
        long bulatB = Math.round(b);
        System.out.println("\nHasil pembulatan A = " + bulatA);
        System.out.println("Hasil pembulatan B = " + bulatB);

        // 2. Math.min() - fungsinya nyari nilai terkecil dari keduanya
        long terkecil = Math.min(bulatA, bulatB);
        System.out.println("Nilai terkecil     = " + terkecil);

        // 3. Math.abs() - fungsinya ngubah nilai terkecil menjadi positif (absolut)
        long absolut = Math.abs(terkecil);
        System.out.println("Nilai absolutnya   = " + absolut);
    }
}
