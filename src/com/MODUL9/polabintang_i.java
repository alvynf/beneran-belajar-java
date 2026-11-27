package com.MODUL9;
import java.util.Scanner;
public class polabintang_i {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int baris, kolom;
        System.out.print("Masukan jumlah baris = ");
        baris = masuk.nextInt();
        System.out.print("Masukan jumlah kolom = ");
        kolom = masuk.nextInt();
       // perulangan bertingkat
       for (int i = 1; i <= baris; i++) {
        // ^untuk baris
            for (int j = 1; j <= i; j++) { //"kolom" jadi "i"
            // ^untuk kolom
                System.out.print("* ");
            }
        System.out.println(); // buat pindah baris
       }
    }
}