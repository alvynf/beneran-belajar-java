package com.MODUL12;

import java.util.Scanner;

public class Tugas2 {
    // Method penjumlahan
    static double tambah(double a, double b) {
        return a + b;
    }

    // Method pengurangan
    static double kurang(double a, double b) {
        return a - b;
    }

    // Method perkalian
    static double kali(double a, double b) {
        return a * b;
    }

    // Method pembagian
    static double bagi(double a, double b) {
        return a / b;
    }

    // Method nampilin menu
    static void tampilMenu() {
        System.out.println("\n=== KALKULATOR SEDERHANA ===");
        System.out.println("1. Penjumlahan (+)");
        System.out.println("2. Pengurangan (-)");
        System.out.println("3. Perkalian   (*)");
        System.out.println("4. Pembagian   (/)");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu (1-5): ");
    }

    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int pilihan;

        do {
            tampilMenu();
            pilihan = masuk.nextInt();

            if (pilihan >= 1 && pilihan <= 4) {
                System.out.print("Masukkan bilangan pertama : ");
                double angka1 = masuk.nextDouble();

                System.out.print("Masukkan bilangan kedua   : ");
                double angka2 = masuk.nextDouble();

                switch (pilihan) {
                    case 1:
                        System.out.println("Hasil: " + angka1 + " + " + angka2 + " = " + tambah(angka1, angka2));
                        break;
                    case 2:
                        System.out.println("Hasil: " + angka1 + " - " + angka2 + " = " + kurang(angka1, angka2));
                        break;
                    case 3:
                        System.out.println("Hasil: " + angka1 + " * " + angka2 + " = " + kali(angka1, angka2));
                        break;
                    case 4:
                        if (angka2 == 0) {
                            System.out.println("Error: Tidak bisa membagi dengan nol!");
                        } else {
                            System.out.println("Hasil: " + angka1 + " / " + angka2 + " = " + bagi(angka1, angka2));
                        }
                        break;
                }
            } else if (pilihan != 5) {
                System.out.println("Pilihan tidak valid, silakan pilih 1-5.");
            }

        } while (pilihan != 5);

        System.out.println("Terima kasih telah menggunakan kalkulator.");
        masuk.close();
    }
}
