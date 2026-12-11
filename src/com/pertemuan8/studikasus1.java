package com.pertemuan8;

import java.util.Scanner;

public class studikasus1 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        String paket, perte, topel;
        String ulang = "y";
        int harga;

        while (ulang.equals("y")) {
            harga = 0;

            System.out.print("Pilih paket(online/offline) = ");
            paket = masuk.nextLine();

            System.out.print("Pilih pertemuan(A/B) = ");
            perte = masuk.nextLine();
            switch (paket) {
                case "online":
                    switch (perte) {
                        case "A":
                            harga = 500000;
                            break;
                        case "B":
                            harga = 700000;
                            break;
                    }
                    break;

                case "offline":
                    switch (perte) {
                        case "A":
                            harga = 700000;
                            break;
                        case "B":
                            harga = 1000000;
                            break;
                    }
                    break;
            }
            System.out.print("TOEFL ? (y/t) = ");
            topel = masuk.nextLine();
            switch (topel) {
                case "y":
                    harga = harga + 200000;
                    break;
            }
            System.out.println("Total bayar = " + harga);
            System.out.print("Ingin simulasi lagi? (y/t) = ");
            ulang = masuk.nextLine();
        }
    }
}