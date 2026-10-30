package com.MODUL4;

import java.util.Scanner;

public class JenisSegitiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sisi1, sisi2, sisi3;

        System.out.println(":::.Program Penentuan Jenis Segitiga.:::");
        System.out.print("Masukkan panjang sisi pertama: ");
        sisi1 = input.nextInt();
        System.out.print("Masukkan panjang sisi kedua: ");
        sisi2 = input.nextInt();
        System.out.print("Masukkan panjang sisi ketiga: ");
        sisi3 = input.nextInt();

        if (sisi1 == sisi2 && sisi2 == sisi3) {
            System.out.println("Segitiga sama sisi");
        } else if (sisi1 == sisi2 || sisi2 == sisi3 || sisi1 == sisi3) {
            System.out.println("Segitiga sama kaki");
        } else {
            System.out.println("Segitiga sembarang");
        }
    input.close();
    }

}