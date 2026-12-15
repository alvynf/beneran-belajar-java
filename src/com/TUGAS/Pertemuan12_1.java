package com.TUGAS;

public class Pertemuan12_1 {
    static int hitung(int JumlahKG, int HargaBeras, int JumlahLiter, int HargaMinyak) {
        int TotalHargaBeras = JumlahKG * HargaBeras;
        int TotalHargaMinyak = JumlahLiter * HargaMinyak;
        return TotalHargaBeras + TotalHargaMinyak;
    }

    public static void main(String[] args) {
        System.out.println("Ibu membeli beras 3 kg, ibu juga membeli minyak 2 liter");
        int Total = hitung(3, 15000, 2, 18000);
        System.out.println("(3kg * 15.000 harga beras) + (2 liter * 18.000 harga minyak)");
        System.out.println("Jadi totalya = " + Total);
    }
}
