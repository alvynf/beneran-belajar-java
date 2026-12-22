package com.MODUL12;

import java.util.Scanner;

public class Latihan4 {
    static String nama, nim, jurusan, alamat;
    static int semester;

    // Method InputData()
    static void InputData() {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT BIODATA MAHASISWA ===");
        System.out.print("Nama     : ");
        nama = input.nextLine();

        System.out.print("NIM      : ");
        nim = input.nextLine();

        System.out.print("Jurusan  : ");
        jurusan = input.nextLine();

        input.close();
    }

    // Method void tampilData()
    static void tampilData() {
        System.out.println("\n=== BIODATA MAHASISWA ===");
        System.out.println("Nama     : " + nama);
        System.out.println("NIM      : " + nim);
        System.out.println("Jurusan  : " + jurusan);
    }

    // Method main()
    public static void main(String[] args) {
        InputData();
        tampilData();
    }
}
