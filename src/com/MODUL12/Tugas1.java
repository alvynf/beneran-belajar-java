package com.MODUL12;

import java.util.Scanner;

public class Tugas1 {
    // Method 1: Konversi Celsius ke Reamur
    static double keReamur(double celsius) {
        return (4.0 / 5.0) * celsius;
    }

    // Method 2: Konversi Celsius ke Fahrenheit
    static double keFahrenheit(double celsius) {
        return (9.0 / 5.0) * celsius + 32;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan suhu dalam Celsius: ");
        double celsius = input.nextDouble();

        System.out.println("\n=== HASIL KONVERSI SUHU ===");
        System.out.printf("%.2f °C = %.2f °R\n", celsius, keReamur(celsius));
        System.out.printf("%.2f °C = %.2f °F\n", celsius, keFahrenheit(celsius));

        input.close();
    }
}
