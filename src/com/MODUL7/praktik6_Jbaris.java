package com.MODUL7;
import java.util.Scanner;
public class praktik6_Jbaris {
    public static void main(String[]args) {
        Scanner in = new Scanner(System.in);
        int j_baris = in.nextInt();
        for(int baris = 1; baris <= j_baris; baris++){
            for(int s = 1; s <= baris; s++) {
                System.out.print("*  ");
            }
        System.out.println();
        }
    }
}