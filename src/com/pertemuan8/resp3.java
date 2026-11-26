package com.pertemuan8;
public class resp3 {
    public static void main(String[]args) {
        int p;
        for(p=3;p<=10;p++) {
            for(int q=10;q>=2;q--) {
                q--;
                int r=p+q;
                System.out.print(r+" ");
            }
        System.out.println(p);
        p+=2;
        }
    }
}