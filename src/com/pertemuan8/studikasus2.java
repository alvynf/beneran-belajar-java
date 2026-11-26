package com.pertemuan8;
import java.util.Scanner;
public class studikasus2 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        System.out.print("Masukkan batas : ");
        int batas = masuk.nextInt();
        if (batas < 3) {
            System.out.println("salah masukkan batas");
        } else {
            int angka = 3;

            while (angka <= batas) {
                if (angka % 3 == 0 && angka % 2 != 0) {
                    System.out.print(angka + " ");
                }
                angka++;
            }
            System.out.println();
        }
        masuk.close();
    }
}