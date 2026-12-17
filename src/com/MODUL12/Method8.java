package com.MODUL12;

import java.util.Scanner;

public class Method8 {
    public static int Jumlah(int angka) {
        return angka;
    }

    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);

        System.out.print("Masukan sebuah angka = ");
        int angka = masuk.nextInt();
        System.out.println("Hasil pemanggilan method");
        System.out.println(Jumlah(angka));
    }
}
