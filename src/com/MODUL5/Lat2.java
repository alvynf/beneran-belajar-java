package com.MODUL5;
import java.util.Scanner;
public class Lat2 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);

        int pilihan;
        int tipeMobil;
        int tipeMotor;
        System.out.println("::.Harga Mobil/Motor.::");
        System.out.println("=====Menu pilihan======");

        System.out.println("1. Mobil");
        System.out.println("2. Motor");
        System.out.print("Masukan pilihan (1 atau 2) : ");
        pilihan = masuk.nextInt();
        
        if (pilihan == 1) {
            System.out.println("=====Pilihan Mobil======");
            System.out.println("1. Jazz");
            System.out.println("2. Brio");
            System.out.println("3. Mobilio");
            System.out.print("Masukan pilihan 1,2 atau 3) : ");
            tipeMobil = masuk.nextInt();

            if (tipeMobil == 1) {
                System.out.println("Harga Mobil Jazz = 170 jt");
            }
            else if (tipeMobil == 2) {
                System.out.println("Harga Mobil Brio = 120 jt");
            }
            else if (tipeMobil == 2) {
                System.out.println("Harga Mobil Mobilio = 170 jt");
            }
            else {
                System.out.println("Tipe mobil tidak ada!");
            }
        }
        else if (pilihan == 2) {
            System.out.println("=====Pilihan Motor======");
            System.out.println("1. Vario");
            System.out.println("2. Beat");
            System.out.println("3. Vixion");
            System.out.print("Masukan pilihan 1,2 atau 3) : ");
            tipeMotor = masuk.nextInt();

            if (tipeMotor == 1) {
                System.out.println("Harga Motor Vario = 16 jt");
            }
            else if (tipeMotor == 2) {
                System.out.println("Harga Motor Beat = 14 jt");
            }
            else if (tipeMotor == 3) {
                System.out.println("Harga Motor Vixion = 20 jt");
            }
             else {
                System.out.println("Tipe mobil tidak ada!");
            }
        }
        else {
            System.out.println("Salah woi!, masukan 1 atau 2.");
        }
    masuk.close();
    } 
}