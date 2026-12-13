package com.MODUL11;

public class KombinasiBinerArray {
    public static void main(String[] args) {
        int[][] data = new int[8][3];
        int baris = 0;

        // Mengisi array 2 dimensi [8][3]
        for (int i = 0; i <= 1; i++) {
            for (int j = 0; j <= 1; j++) {
                for (int k = 0; k <= 1; k++) {
                    data[baris][0] = i;
                    data[baris][1] = j;
                    data[baris][2] = k;
                    baris++;
                }
            }
        }

        // Menampilkan isi array 2 dimensi
        for (int i = 0; i < data.length; i++) {
            System.out.println(data[i][0] + " | " + data[i][1]
                    + " | " + data[i][2]);
        }
    }
}