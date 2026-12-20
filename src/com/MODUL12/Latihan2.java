package com.MODUL12;

import java.util.Scanner;

public class Latihan2 {
    static String cekGanjilGenap(int angka) {
        if (angka % 2 == 0) {
            return "Genap";
        } else {
            return "Ganjil";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan sebuah bilangan: ");
        int bilangan = input.nextInt();

        System.out.println(bilangan + " adalah bilangan " + cekGanjilGenap(bilangan));
    }
}
