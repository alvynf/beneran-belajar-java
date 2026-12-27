package com.MODUL13;

import java.util.Scanner;

public class Method13_6 {
    public static boolean[] cekGanjilGenapArray(int[] x) {
        boolean[] hasil = new boolean[10];
        for (int i = 0; i < x.length; i++) {
            hasil[i] = (x[i] % 2 == 0);
        }
        return hasil;
    }

    public static void main(String[] args) {
        int[] data = new int[10];
        Scanner scan = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            System.out.print("Masukkan data ke-" + (i + 1) + ": ");
            data[i] = scan.nextInt();
        }

        boolean[] hasilCek = cekGanjilGenapArray(data);
        System.out.println("==========================");
        System.out.println("== Hasil Pengecekan ======");
        System.out.println("==========================");
        for (int i = 0; i < 10; i++) {
            String status = hasilCek[i] ? "Genap" : "Ganjil";
            System.out.println(" " + data[i] + " -> " + status);
        }
    }
}
