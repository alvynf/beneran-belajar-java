package com.MODUL9;

import java.util.Random;
import java.util.Scanner;
public class for_if5_dowhile {
      public static void main(String arg[]) {
        String prinsip;
        int i, pil, acak;
        Scanner masuk = new Scanner(System.in);
        Random rd = new Random();
        System.out.println("Menu");
        System.out.println("1. Bilangan Random");
        System.out.println("2. Semboyan Hidup");
        System.out.print("Masukan pilihan anda = ");
        pil = masuk.nextInt();
        if (pil == 1) {
            System.out.println(" angka keberuntunganmu adalah =");
            i = 1; // penilaian lah
            do {
                acak = rd.nextInt(20);
                System.out.println(acak);
                i++; 
            } while (i <= 3); // Cek kondisi di akhir (jangan lupa titik koma)
        } else {
            System.out.print("Masukan prinsip hidup anda = ");
            prinsip = masuk.next();
            System.out.println("Prinsipmu adalah : " + prinsip);
        }
    }
}