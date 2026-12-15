package com.MODUL10;

import java.util.Scanner;

public class datamhsw {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        String nama[] = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Masukan Nama Mahasiswa ke-" + (i + 1) + " = ");
            nama[i] = masuk.nextLine();
        }
        System.out.print("\nMasukkan indeks mahasiswa yang ingin dilihat (0 - 4): ");
        int index = masuk.nextInt();

        // tugas 2
        if (index >= 0 && index < nama.length) {
            System.out.println("Nama pada indeks " + index + " adalah: " + nama[index]);
        } else {
            System.out.println("data indeks yang anda masukkan tidak valid?.");
        }
    }
}