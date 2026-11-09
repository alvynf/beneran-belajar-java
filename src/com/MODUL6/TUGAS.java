package com.MODUL6;
import java.util.Scanner;
public class TUGAS {
    public static void main(String[]args) {
        Scanner in = new Scanner(System.in);
        int x = 1;              
        double jumlah = 0;
        double data;
        int banyakData;

        System.out.print("Banyaknya data : ");
        banyakData = in.nextInt();

        do {
            System.out.print("Data ke-" + x + " : ");
            data = in.nextDouble();
            
            jumlah += data;
            x++;
        }
        while (x <= banyakData);
        double rataRata = jumlah / banyakData;

        System.out.println("Rata-rata : " + rataRata);
        System.out.println("Jumlah : " + jumlah);
    }
    
}
/*Hitunglah jumlah dan rata-rata bilangan positif, dimana banyaknya data ditentukan
dari data yang dimasukan dengan keyboard, contoh hasil output yang diinginkan sbb:
Banyaknya data : 4
Data ke-1 : 3
Data ke-2 : 5
Data ke-3 : 2
Data ke-4 : 6
Rata-rata : 4.0
Jumlah : 16.0
Press any key to continue . . . */ 