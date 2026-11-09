package com.MODUL6;
public class UlangWhile2_modip {
    public static void main(String[] args) {
        int angka = 10;
        int total = 0;

        System.out.println("Deret angka");
        while (angka >= 2) {
            System.out.print(angka + " ");
            total += angka;
            angka -= 2;
        }
        System.out.println();
        System.out.println("Jumlah deret = "+ total);
    }
}