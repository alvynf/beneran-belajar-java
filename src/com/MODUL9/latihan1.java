package com.MODUL9;
import java.util.Scanner;
public class latihan1 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        System.out.print("Masukan banyaknya data = ");
        int banyakdata = masuk.nextInt();
        double total = 0;
        for (int x = 1; x <= banyakdata; x++) {
            System.out.print("Masukan data ke-"+x +" = ");
            double isian = masuk.nextDouble();
            total += isian;
        }
        Double rataratah = total / banyakdata;
        System.out.println();
        
        System.out.println("Hasil menghitung =");
        System.out.println("Jumlah = "+total);
        System.out.println("Rata-rata ="+rataratah);
    }
}