package com.MODUL12;

public class Method5 {
    public int Jumlah() { // ngilangin static
        int a = 8, b = 10;
        return (a + b);
    }

    public static void main(String[] args) {
        System.out.println("Hasil pemanggilan method jumlah");
        System.out.println(Jumlah());
    }
}
