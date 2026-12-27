package com.MODUL13;

import java.util.Scanner;
import java.util.Arrays;

public class Method13_10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] nilai = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            nilai[i] = input.nextInt();
        }
        Arrays.sort(nilai); // method bawaan Arrays
        System.out.println("Nilai setelah diurutkan:");
        for (int n : nilai) {
            System.out.print(n + " ");
        }
    }
}