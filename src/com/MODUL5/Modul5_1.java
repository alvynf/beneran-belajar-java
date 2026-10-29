package com.MODUL5;

public class Modul5_1 {
     public static void main(String[] args) {
        int bill;

        bill = 5;

        switch(bill % 2) {
            case 0:
                System.out.println("Bilangan genap");
                break;
            case 1:
                System.out.println("Bilangan ganjil");
                break;
            default:
                System.out.println("Salah bilangan");
                break;
        }
     }
}
