package com.TUGAS;

public class Pertemuan12_2 {
    public static int HitungLuas(int Panjang, int Lebar) {
        return Panjang * Lebar;
    }

    public static void main(String[] args) {
        int Panjang = 12;
        int Lebar = 8;
        int Luas = HitungLuas(Panjang, Lebar);
        System.out.println("Luas taman andi = " + Luas + "meter");
    }
}
