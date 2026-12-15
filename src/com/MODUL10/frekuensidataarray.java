package com.MODUL10;

import java.util.Scanner;

public class frekuensidataarray {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int[] angka = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print("Masukan data ke-" + (i + 1) + " = ");
            angka[i] = masuk.nextInt();
        }
        System.out.print("\nMasukan angka yang ingin dicari drekuensinya = ");
        int cari = masuk.nextInt();

        int jumlah = 0;
        for (int i = 0; i < 10; i++) {
            if (angka[i] == cari) {
                jumlah++;
            }
        }
        System.out.println("Angka " + cari + " muncul sebanyak " + jumlah + " kali.");
    }
}