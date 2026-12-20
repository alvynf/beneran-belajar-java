package com.MODUL12;

public class MethodLuasPersegi12 {
    static void HitungLuasPersegi(int sisi) {
        int luas = sisi * sisi;
        System.out.println("Luas persegi = " + luas);
    }

    static void HitungLuasPersegiPanjang(int panjang, int lebar) {
        int luas = panjang * lebar;
        System.out.println("Luas persegi panjang = " + luas);
    }

    static void HitungLuasSegitiga(double alas, double tinggi) {
        double luas = 0.5 * alas * tinggi;
        System.out.println("Luas segitiga = " + luas);
    }

    public static void main(String[] args) {
        HitungLuasPersegi(5);
        HitungLuasPersegiPanjang(8, 4);
        HitungLuasSegitiga(6, 5);
    }
}
