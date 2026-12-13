package com.MODUL11;

import java.util.Scanner;

public class JavaApplication2Identitas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mhs, banyakTes = 3, nilai[][], ntt[], ntr[];
        float rata[], jumlah[], rtt, rtr;
        String identitas[][]; // nambah array 2D untuk Nama, NIM, Jurusan

        System.out.print("Masukkan Jumlah Mahasiswa : ");
        mhs = input.nextInt();
        input.nextLine(); // bersihkan sisa tombol Enter setelah nextInt()

        identitas = new String[mhs][3]; // [mhs baris][3 kolom: Nama, NIM, Jurusan]
        nilai = new int[mhs][banyakTes];
        jumlah = new float[mhs];
        rata = new float[mhs];
        ntt = new int[banyakTes];
        ntr = new int[banyakTes];
        System.out.println();

        for (int h = 0; h < mhs; h++) { // Mahasiswa
            System.out.println("Mahasiswa " + (h + 1));

            // Input identitas mahasiswa ke dalam array 2D
            System.out.print("Nama    : ");
            identitas[h][0] = input.nextLine();
            System.out.print("NIM     : ");
            identitas[h][1] = input.nextLine();
            System.out.print("Jurusan : ");
            identitas[h][2] = input.nextLine();

            for (int i = 0; i < banyakTes; i++) { // Tes keberapa
                System.out.print("Nilai Tes " + (i + 1) + " : ");
                nilai[h][i] = input.nextInt();
                jumlah[h] = jumlah[h] + nilai[h][i];
            }
            // Bersihkan sisa Enter sebelum lanjut input Nama mhs berikutnya
            input.nextLine();

            rata[h] = jumlah[h] / banyakTes;
            System.out.println();
        }

        for (int i = 0; i < banyakTes; i++) {
            ntt[i] = nilai[0][i];
            ntr[i] = nilai[0][i];
        }
        rtt = rata[0];
        rtr = rata[0];

        for (int i = 0; i < banyakTes; i++) {
            for (int j = 0; j < mhs; j++) {
                if (ntt[i] < nilai[j][i]) {
                    ntt[i] = nilai[j][i];
                }
                if (ntr[i] > nilai[j][i]) {
                    ntr[i] = nilai[j][i];
                }
            }
        }

        for (int i = 0; i < mhs; i++) {
            if (rtt < rata[i]) {
                rtt = rata[i];
            }
            if (rtr > rata[i]) {
                rtr = rata[i];
            }
        }

        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Daftar Nilai Mahasiswa : ");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println();

        // Header & isi tabel memakai printf agar kolom Nama, NIM, Jurusan lurus rapi
        System.out.printf("%-18s %-14s %-16s %-8s %-8s %-8s %-10s%n",
                "Nama", "NIM", "Jurusan", "Test 1", "Test 2", "Test 3", "Rata-rata");

        for (int j = 0; j < mhs; j++) {
            System.out.printf("%-18s %-14s %-16s ",
                    identitas[j][0], identitas[j][1], identitas[j][2]);

            for (int k = 0; k < banyakTes; k++) {
                System.out.printf("%-8d ", nilai[j][k]);
            }
            System.out.printf("%-10.2f%n", rata[j]);
        }

        System.out.println();
        System.out.printf("%-50s ", "Nilai Tertinggi");
        for (int j = 0; j < banyakTes; j++) { // Nilai tertinggi
            System.out.printf("%-8d ", ntt[j]);
        }
        System.out.printf("%-10.2f%n", rtt); // Rata-rata tertinggi

        System.out.printf("%-50s ", "Nilai Terendah");
        for (int j = 0; j < banyakTes; j++) { // Nilai terendah
            System.out.printf("%-8d ", ntr[j]);
        }
        System.out.printf("%-10.2f%n", rtr); // Rata-rata terendah
    }
}