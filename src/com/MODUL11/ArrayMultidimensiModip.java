package com.MODUL11;

public class ArrayMultidimensiModip {
    public static void main(String[] args) {
        String entry[][][] = {
                { { "vianslezer", "100411052", "Surabaya" },
                        { "Echa", "100411025", "Jakarta" },
                        { "Masayu", "100411024", "Malang" } } };

        for (int i = 0; i < entry.length; i++) {
            for (int j = 0; j < entry[i].length; j++) {
                System.out.println("Nama   : " + entry[i][j][0]);
                System.out.println("Nim    : " + entry[i][j][1]);
                System.out.println("Alamat : " + entry[i][j][2]);
                System.out.println("-------------------------");
            }
        }
    }
}