package com.MODUL12;

public class Method6 {
    public int Jumlah() { // ngilangin static
        int a = 8, b = 10;
        return (a + b);
    }

    public static void main(String[] args) {
        Method6 obyek = new Method6();
        System.out.println("Hasil pemanggilan method jumlah");
        System.out.println(obyek.Jumlah());
    }
}
