package com.MODUL12;

public class Method2 {
    public static void CetakKalimat() {
        System.out.println("Di dalam method kalimat");
    }

    public static void main(String[] args) {
        CetakKalimat();
        System.out.println("di dalam main");
        CetakKalimat();
    }
}
