package com.MODUL7;

public class outputpyramid {
    public static void main(String[]args) {
        int baris, kolom;
        baris = 1;
        while(baris <= 5){
            kolom = 1;
            while (kolom <= baris) {
                System.out.print(kolom + " ");
                kolom++;
            }
            System.out.println(); // Pindah baris
            baris++;
        }
        baris = 4;
        while(baris >= 1) {
            kolom = 1;
            while (kolom <= baris) {
                System.out.print(kolom + " ");
                kolom++;
            }
        System.out.println();
        baris--;
        }
    }
}