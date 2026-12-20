package com.MODUL12;

import java.util.Scanner;

public class Latihan1 {
    static int cariMaksimum(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    static int cariMinimum(int a, int b) {
        if (a < b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        int bil1 = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        int bil2 = input.nextInt();

        System.out.println("Nilai maksimum = " + cariMaksimum(bil1, bil2));
        System.out.println("Nilai minimum  = " + cariMinimum(bil1, bil2));
    }
}
