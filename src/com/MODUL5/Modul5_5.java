package com.MODUL5;
import java.util.Scanner;
public class Modul5_5 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        Scanner muasok = new Scanner(System.in);
        String pill, jenis;
        System.out.println("::.Hitung persegi atau linngkaran.::");
        System.out.println("====================================");
        System.out.print("Masukkan pilihan (persegi/lingkaran) = ");
        pill = masuk.nextLine();
        switch(pill) {
            case "persegi":
                int sisi;
                System.out.print("masukkan sisi : ");
                sisi = masuk.nextInt();
                masuk.nextLine();
                System.out.print("luas/keliling : ");
                jenis = muasok.nextLine();
                switch(jenis) {
                    case "luas":
                        int luas=sisi*sisi;
                        System.out.println("Luas persegi : "+luas);
                        break;
                    case "keliling":
                        int kel=4*sisi;
                        System.out.println("Keliling persegi : "+kel);
                        break;
                    default :
                        System.out.println("Salah masukkan jenis");
                        break;
                }
                break;

            case "lingkaran":
                double jari;
                System.out.print("masukkan jari-jari : ");
                jari=masuk.nextDouble();
                masuk.nextLine();
                System.out.print("luas/keliling : ");
                jenis=muasok.nextLine();
                switch(jenis) {
                    case "luas":
                        double luas=3.14*jari*jari;
                        System.out.println("Luas lingkaran : "+luas);
                        break;
                    case "keliling":
                        double kell=2*3.14*jari;
                        System.out.println("Luas lingkaran : "+kell);
                        break;
                    default :
                        System.out.println("Salah masukkan jenis");
                        break;
                }
                break;

            default :
                System.out.println("Salah masukkan pilihan");

            }
        masuk.close();
        muasok.close();
    }
}