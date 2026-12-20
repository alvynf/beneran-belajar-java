package com.MODUL12;

public class MethodOverLoading15 {
    static int tambah(int a, int b) {
        return (a + b);
    }

    static double tambah(double a, double b) {
        return (a + b);
    }

    public static void main(String[] args) {
        System.out.println("Hasil int = " + tambah(3, 4));
        System.out.println("Hasil double = " + tambah(2.5, 4.5));
    }
}
