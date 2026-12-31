package com.TUGAS;

import java.util.Scanner;

public class Pertemuan14_1 {
    public static int S(int n) {
        if (n == 1) {
            return 1;
        } else {
            return n + S(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Masukkan nilai n: ");
        int n = scan.nextInt();

        System.out.println("Hasil deret S = " + S(n));
    }
}