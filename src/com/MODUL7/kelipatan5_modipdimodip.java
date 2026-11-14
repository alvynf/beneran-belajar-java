package com.MODUL7;
import java.util.Scanner;
public class kelipatan5_modipdimodip {
    public static void main(String[]args){
        Scanner muasok = new Scanner(System.in);
        int bil = 5;
        int Bawal, Bakhir, hasil;
        int total = 0;
        System.out.print("Masukan batas awal = ");
        Bawal = muasok.nextInt();
        System.out.print("Masukan batas akhir = ");
        Bakhir = muasok.nextInt();
        for( ; Bawal <= Bakhir; Bawal++){
            hasil = bil * Bawal;
            System.out.println(hasil +("  (5 * "+ Bawal + ")"));

            total = total + hasil;
        }
    System.out.println("Total penjumlahan = " + total);
    }
}