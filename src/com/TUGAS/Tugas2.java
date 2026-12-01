package com.TUGAS;

public class Tugas2 {
    public static void main(String[] args) {
        int[] angka = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        for (int i = 0; i < angka.length; i++) {
            if (angka[i] % 2 != 0) {
                int kuadrat = angka[i] * angka[i];
                System.out.println(angka[i] + " kuadrat = " + kuadrat);
            }
        }
    }
}