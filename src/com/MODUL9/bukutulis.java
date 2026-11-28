package com.MODUL9;
import java.util.Scanner;
public class bukutulis {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int paket, JB, jbpb;
        int tot = 0;
        System.out.print("Masukan jumlah paket = ");
        paket = masuk.nextInt();
        System.out.println();
        for(int a = 1; a <= paket; a++) {
            System.out.println("Paket ke-"+a);
            System.out.print("Masukan jumlah bungkus dalam paket ini = ");
            JB = masuk.nextInt();
            for (int b = 1; b <= JB; b++) {
                System.out.print("Masukan jumlah buku pada bumgkus ke-"+b +" = ");
                jbpb = masuk.nextInt();
                tot += jbpb;
            }
        System.out.println();
        } 
        System.out.print("Total semua buku tulis adalah = "+tot);
    }
}