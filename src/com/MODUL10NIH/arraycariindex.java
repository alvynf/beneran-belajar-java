package com.MODUL10NIH;

import java.util.Scanner;
public class arraycariindex {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int[] angka = new int[7];
        for(int i = 0; i < 7; i++) {
            System.out.print("Masukan angka ke-" +(i + 1) +" = ");
            angka[i] = masuk.nextInt();
        }
        System.out.print("\nMasukan angka yang ingin dicari =");
        int cari = masuk.nextInt();

        int index = -1;
        for(int i = 0; i < 7; i++) {
            if(angka[i] == cari) {
                index = i;
                break;
            }
        }
        if(index == -1)
            System.out.println("Angka tidak ditemukan.");
        else
            System.out.println("Angka ditemukan pada index ke-"+index);
            
    }
}