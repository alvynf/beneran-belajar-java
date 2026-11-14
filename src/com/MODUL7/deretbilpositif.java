package com.MODUL7;

public class deretbilpositif {
    public static void main(String[]args) {
        int total = 0;
        for(int bil = 1; bil < 20; bil ++){
            System.out.print(bil +" ");
        total = total + bil;
        }
    System.out.println();
    System.out.println("Jumlah = "+total);
    }
}