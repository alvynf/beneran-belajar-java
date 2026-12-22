package com.MODUL12;

import java.util.Scanner;

public class Latihan3 {

    // Parameter tipe int (buat bilangan bulat)
    static String cekGanjilGenap(int angka) {
        if (angka % 2 == 0) {
            return "Genap";
        } else {
            return "Ganjil";
        }
    }

    // Overloading? pake parameter tipe double (buat bilangan desimal)
    static String cekGanjilGenap(double angka) {
        if (angka % 1 != 0) {
            return "Bukan bilangan bulat (tidak termasuk ganjil/genap)";
        } else if (angka % 2 == 0) {
            return "Genap";
        } else {
            return "Ganjil";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // method 1 (int)
        System.out.print("Masukkan bilangan bulat: ");
        int bilBulat = input.nextInt();
        System.out.println(bilBulat + " adalah bilangan " + cekGanjilGenap(bilBulat));

        // method 2 (double)
        System.out.print("Masukkan bilangan desimal: ");
        double bilDesimal = input.nextDouble();
        System.out.println(bilDesimal + " -> " + cekGanjilGenap(bilDesimal));
    }
}
