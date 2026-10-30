package com.MODUL5;

import java.util.Scanner;
//tk,ka,mi
//ti, si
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
                default:
                    System.out.println("Kode tidak ditemukan");
                    break;
            }
        input.close();
     }
}