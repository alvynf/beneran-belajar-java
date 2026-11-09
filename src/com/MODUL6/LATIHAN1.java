package com.MODUL6;
import java.util.Scanner;
public class LATIHAN1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int bil, batas;

        System.out.print("Masukan bilangan = ");
        bil = input.nextInt();
        System.out.print("Masukan batas cetak = ");
        batas = input.nextInt();

        if (bil % 2 == 0 ) {
            bil ++;
        }
        System.out.println("Deret bilangan ganjilmu = ");
        do {
            System.out.print(bil + " ");
            bil += 2;
        }
        while (bil <= batas);
    }
}