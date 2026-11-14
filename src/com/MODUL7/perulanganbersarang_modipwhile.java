package com.MODUL7;

public class perulanganbersarang_modipwhile {
    public static void main(String[] args) {
        int bilangan1;
        int bilangan2;

        bilangan1 = 1; // ini nilai awal while luar
        while (bilangan1 <= 3) { // Kondisi
            
            bilangan2 = 1; // ini nilai awal while dalam (berarti WAJIB diriset ke 1 di sini)
            while (bilangan2 <= 2) { // Kondisi while dalam
                System.out.println("[" + bilangan1 + "]" + "[" + bilangan2 + "]");
                bilangan2++;
            }
            bilangan1++;
        }
    }
}