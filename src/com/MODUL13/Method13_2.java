package com.MODUL13;

import java.util.Scanner;

public class Method13_2 {
    public static void cetakUlang(String kalimat, int nUlang) {
        for (int i = 0; i < nUlang; i++) {
            System.out.println(kalimat + (" ") + (i + 1));
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Masukkan kalimat: ");
        String kalimat = scan.nextLine();

        System.out.print("Akan dicetak berapa kali? ");
        int nUlang = scan.nextInt();

        cetakUlang(kalimat, nUlang);
    }
}
