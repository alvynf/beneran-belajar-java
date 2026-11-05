package com.MODUL6;
import java.util.Scanner;
public class UlangWhile2 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        boolean running = true;
        int counter = 0;
        String jawab;
        while (running) {
            System.out.println("UTDI");
            System.out.println("Tampilkan tulisan lagi? [y/n]> ");
            jawab = masuk.nextLine();
            if (jawab.equalsIgnoreCase("n")) {
                running = false;
            } 
        counter++;
        }
    System.out.println("Anda telah menampilkan tulisan sebanyak " + counter + " kali.");
    }
}