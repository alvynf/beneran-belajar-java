package com.MODUL5;
import java.util.Scanner;
public class TugasSPA {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        String jurusan;

        System.out.println("::.Universitas ABC.::");
        System.out.println("===.pilian jurusan.===");
        System.out.println("D3 = TK, KA, MI");
        System.out.println("S1 = TI, SI");
        System.out.print("Pilih jurusan = ");
        jurusan = masuk.next();
        System.out.println("=========.SPA.=========");
        switch (jurusan) {
            case "TK" :
                System.out.println("Jurusan anda = Teknik Komputer (D3)");
                System.out.println("SPA yang harus dibayar = Rp 10.000.000");
                break;
             case "KA" :
                System.out.println("Jurusan anda = Komputerisasi Akutansi (D3)");
                System.out.println("SPA yang harus dibayar = Rp 10.000.000");
                break;
             case "MI" :
                System.out.println("Jurusan anda = Manajemen Informatika (D3)");
                System.out.println("SPA yang harus dibayar = Rp 10.000.000");
                break;
             case "TI" :
                System.out.println("Jurusan anda = Teknik Informatka (S1)");
                System.out.println("SPA yang harus dibayar = Rp 13.000.000");
                break;
             case "SI" :
                System.out.println("Jurusan anda = Sistem Informasi (S1)");
                System.out.println("SPA yang harus dibayar = Rp 12.000.000");
                break;
            default:
                System.out.println("Kode tidak ditemukan");
                break;
        }
    masuk.close();
    }
}
