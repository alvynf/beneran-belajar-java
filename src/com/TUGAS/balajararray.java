package com.TUGAS;

import java.util.Scanner;
public class balajararray {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int data_penduduk[][] = new int [3][4];
        data_penduduk [0][0] = 300;
        data_penduduk [0][1] = 258;
        data_penduduk [0][2] = 299;
        data_penduduk [0][3] = 200;
        data_penduduk [1][0] = 310;
        data_penduduk [1][1] = 320;
        data_penduduk [1][2] = 190;
        data_penduduk [1][3] = 250;
        data_penduduk [2][0] = 120;
        data_penduduk [2][1] = 250;
        data_penduduk [2][2] = 200;
        data_penduduk [2][3] = 220;

        int subtotal;
        int total = 0;
        for (int i = 0; i < 3; i++) {
            subtotal = 0; // Reset tiap ganti kabupaten
            for (int j = 0; j < 4; j++) {
                subtotal = subtotal + data_penduduk[i][j]; // Menjumlahkan 4 tahun
            }
            // Menampilkan nama kabupaten sesuai indeks baris i
            if (i == 0) {
                System.out.println("Sub Total Bantul = " + subtotal);
            } else if (i == 1) {
                System.out.println("Sub Total Sleman = " + subtotal);
            } else if (i == 2) {
                System.out.println("Sub Total Kota Yogyakarta = " + subtotal);
            }

            total = total + subtotal; // Menambahkan ke total keseluruhan
        }

        System.out.println("Total Keseluruhan = " + total);
    }
}