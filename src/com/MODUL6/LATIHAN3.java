package com.MODUL6;
import java.util.Scanner;
public class LATIHAN3 {
    public static void main(String[]args) {
        Scanner in = new Scanner(System.in);
        boolean running = true;
        int counter = 0;
        String jawab;
        do {
            System.out.println("UTDI");
            System.out.print("Tampilkan tulisan lagi? [y/n]> ");
            jawab = in.nextLine();

            if (jawab.equals("n")) {
                running = false;
            }
        counter++;
        }
        while (running);
        System.out.println("Anda telah menampilkan tulisan sebanyak " + counter + " kali.");

    }
}
//bentuk do-while