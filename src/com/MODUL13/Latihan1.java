package com.MODUL13;

import java.util.Scanner;

public class Latihan1 {
    public static String konversiNilai(int nilai) {
        if (nilai >= 81 && nilai <= 100) {
            return "A";
        } else if (nilai >= 61 && nilai <= 80) {
            return "B";
        } else if (nilai >= 41 && nilai <= 60) {
            return "C";
        } else if (nilai >= 21 && nilai <= 40) {
            return "D";
        } else if (nilai >= 0 && nilai <= 20) {
            return "E";
        } else {
            return "Nilai tidak valid (harus 0 - 100)";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai angka: ");
        int nilai = input.nextInt();

        String huruf = konversiNilai(nilai);
        System.out.println("Nilai huruf = " + huruf);
    }
}
