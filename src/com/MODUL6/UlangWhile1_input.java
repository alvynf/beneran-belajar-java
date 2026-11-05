package com.MODUL6;
import java.util.Scanner;
public class UlangWhile1_input {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int bil, batas;
        System.out.print("Masukkan bilangan: ");
        bil = masuk.nextInt();
        System.out.print("Masukkan batas: ");
        batas = masuk.nextInt();
        System.out.println("================================");
        while (bil <= batas) {
            System.out.println(bil);
            bil = bil + 1;
        }
    }
}