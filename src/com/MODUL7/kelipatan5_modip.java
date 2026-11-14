package com.MODUL7;
import java.util.Scanner;
public class kelipatan5_modip {
    public static void main(String[]args){
        Scanner muasok = new Scanner(System.in);
        int bil = 5;
        int Bawal, Bakhir;
        System.out.print("Masukan batas awal = ");
        Bawal = muasok.nextInt();
        System.out.print("Masukan batas akhir = ");
        Bakhir = muasok.nextInt();
        for( ; Bawal <= Bakhir; Bawal++){
            System.out.println(bil * Bawal +("  (5 * "+ Bawal + ")"));
        }
    }
}