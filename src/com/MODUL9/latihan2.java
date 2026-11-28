package com.MODUL9;
import java.util.Scanner;
public class latihan2 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        System.out.print("Masukan banyaknya data = ");
        int banyakdata = masuk.nextInt();
        int total = 0;
        for (int x = 1; x <= banyakdata; x++) {
            System.out.print("Masukan data ke-"+x +" = ");
            int isian = masuk.nextInt();
            if (isian % 3 == 0 && isian <= 15) {
                total += isian;
            }
        }
        System.out.println();
        System.out.println("menampilkan jumlah saja, namun yang dijumlah hanya data kelipatan 3 dan tidak lebih dari 15 = "+total);
    }
}