package com.MODUL5;

import java.util.Scanner;

public class Modul5_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String kode;
        System.out.print("Masukkan kode: ");
        kode = input.next();
            switch (kode) {
                case "TI" :
                    System.out.println("Teknik Informatika");
                    break;
                case "TK" :
                    System.out.println("Teknik Komputer");
                    break;
                case "MI" :
                    System.out.println("Manajemen Informatika");
                    break;
                case "SI" :
                    System.out.println("Sistem Informasi");
                    break;
                case "KA" :
                    System.out.println("Komputerisasi Akutansi");
                    break;
                default:
                    System.out.println("Kode tidak ditemukan");
                    break;
            }
        input.close();
     }
}