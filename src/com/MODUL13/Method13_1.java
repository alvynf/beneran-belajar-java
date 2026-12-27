package com.MODUL13;

import java.util.Scanner;

public class Method13_1 {
    public static void CetakUlang(int nUlang) {
        for (int i = 0; i < nUlang; i++) {
            System.out.println("Cetak ke-" + (i + 1));
        }
    }

    public static void main(String[] args) {
        int nUlang;
        Scanner scan = new Scanner(System.in);
        System.out.println("Akan dicetak berapa kali?");
        nUlang = scan.nextInt();
        CetakUlang(nUlang);
    }
}
