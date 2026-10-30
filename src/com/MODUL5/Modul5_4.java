package com.MODUL5;
import java.util.Scanner;
public class Modul5_4 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int nilai;
        System.out.print("Masukkan angka bulat (0 - 100)= ");
        nilai = masuk.nextInt();
            if (nilai >=60) {
                if (nilai >= 80)
                    System.out.println("Nilaimu bagus sekali");
                else
                    System.out.println("Nilaimu bagus");
            }
            else {
                //ini prarktik no 6
                if  (nilai >= 30)
                    System.out.println("Nilaimu kurang");
                else
                    System.out.println("Nilaimu jelek");
            }  
        masuk.close();     
    }
}
