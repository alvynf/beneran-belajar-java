package com.MODUL13;

import java.util.Scanner;

public class Method13_8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan kata: ");
        String kata = input.nextLine();
        String hasil = kata.toUpperCase(); // method bawaan String
        System.out.println("Hasil kapital: " + hasil);
    }
}