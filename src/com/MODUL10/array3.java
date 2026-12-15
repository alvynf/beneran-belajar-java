package com.MODUL10;

public class array3 {
    public static void main(String[] args) {
        // array 1 dimensi
        String[] nama = { "madani", "arjuna", "diyat", "januar", "rangga" };
        int[] umur = { 22, 23, 22, 22, 22 };

        System.out.println("Nama\tUmur");
        // menampilkan array menggunakan foreach
        for (int i = 0; i < nama.length; i++)
            System.out.println(nama[i] + "\t " + umur[i]);
    }
}