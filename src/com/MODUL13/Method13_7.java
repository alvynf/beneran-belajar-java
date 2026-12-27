package com.MODUL13;

import java.util.Scanner;

public class Method13_7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();
        int terbesar = Math.max(a, b); // method bawaan Math
        System.out.println("Nilai terbesar = " + terbesar);
    }
}