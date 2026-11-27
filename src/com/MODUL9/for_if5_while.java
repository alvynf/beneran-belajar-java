package com.MODUL9;
import java.util.Random;
import java.util.Scanner;

public class for_if5_while {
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
            i = 1; // 1. Nilai awal sebelum while
            while (i <= 3) { // 2. Kondisi perulangan
                acak = rd.nextInt(20);
                System.out.println(acak);
                i++;
            }
        } else {
            System.out.print("Masukan prinsip hidup anda = ");
            prinsip = masuk.next();
            System.out.println("Prinsipmu adalah : " + prinsip);
        }
    }
}