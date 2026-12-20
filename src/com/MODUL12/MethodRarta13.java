package com.MODUL12;

public class MethodRarta13 {
    static double HitungRata(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    public static void main(String[] args) {
        double rata = HitungRata(80, 90, 85);
        System.out.println("Nilai Rata-rata = " + rata);
    }
}
