package com.MODUL12;

import java.util.Scanner;

public class Method9 {
    public static int Jumlah(int angka1, int angka2) {
        int Hasil = (angka1 + angka2);
        return Hasil;
    }

    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);

        System.out.println("Masukan dua angka untuk di jumlahkan");
        System.out.print("Masukan angka pertama = ");
        int angka1 = masuk.nextInt();
        System.out.print("Masukan angka kedua = ");
        int angka2 = masuk.nextInt();

        int Hasil = Jumlah(angka1, angka2);
        System.out.println("Hasil pemanggilan method");
        System.out.println(Hasil);
    }
}
