package com.MODUL13;

import java.util.Scanner;

public class Method13_9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan: ");
        double angka = input.nextDouble();
        double akar = Math.sqrt(angka); // method bawaan Math
        System.out.println("Akar kuadrat = " + akar);
    }
}