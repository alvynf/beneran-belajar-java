package com.MODUL9;

public class Tugas2 {
    public static void main(String[] args) {
        int baris = 5;

        for (int i = baris; i >= 1; i--) {
            for (int spasi = 1; spasi <= baris - i; spasi++) {
                System.out.print(" ");
            }
            for (int bintang = 1; bintang <= (2 * i - 1); bintang++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}