package com.pertemuan8;

public class resp3_modip {
    public static void main(String[] args) {
        int p = 3;
        do {
            int q = 10;
            do {
                q--;
                int r = p + q;
                System.out.print(r + " ");
                q--;
            }
            while (q >= 2);
            System.out.println(p);
            p += 2;
            p++;
        }
        while (p <= 10);
    }
}