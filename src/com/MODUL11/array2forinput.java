package com.MODUL11;

import java.util.Scanner;
public class array2forinput {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        String cats[][] = new String[3][2];
       // NGISI input ke dalam indeks array
        for (int i = 0; i < cats.length; i++) {
            System.out.println("Data kucing ke-" + (i + 1));
            System.out.print("Masukan nama kuching = ");
            cats[i][0] = masuk.nextLine(); // Langsung masuk ke baris ke-i, kolom 0 (Nama)

            System.out.print("Masukan warna kuching = ");
            cats[i][1] = masuk.nextLine(); // Langsung masuk ke baris ke-i, kolom 1 (Warna)
            System.out.println();
        }

        // NAMPILIN isi array
        System.out.println("Nama Kucing\tWarna");
        for (int i = 0; i < cats.length; i++) {
            for (int j = 0; j < cats[i].length; j++) {
                System.out.print(cats[i][j]);
                System.out.print("\t\t");
            }
            System.out.println(" ");
        }
    }
}
