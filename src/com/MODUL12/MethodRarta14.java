package com.MODUL12;

import java.util.Scanner;

public class MethodRarta14 {
    static double HitungRata(int bil1, int bil2, int bil3) {
        return (bil1 + bil2 + bil3) / 3.0;
    }

    public static void main(String[] args) {
        Scanner Masuk = new Scanner(System.in);
        System.out.println("Hitung rata-rata dari 3 bilangan");
        System.out.println("Masukan bilangan pertama = ");
        int bil1 = Masuk.nextInt();
        System.out.println("Masukan bilangan kedua = ");
        int bil2 = Masuk.nextInt();
        System.out.println("Masukan bilangan ketiga = ");
        int bil3 = Masuk.nextInt();
        double rata = HitungRata(bil1, bil2, bil3);
        System.out.println("Nilai Rata-rata = " + rata);
    }
}
