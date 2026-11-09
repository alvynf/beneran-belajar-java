package com.MODUL6;

public class LATIHAN2 {
    public static void main(String[]args){
       System.out.println("Celcius | Fahrenheit");
        System.out.println("--------------------");

        int celcius = 20;

        do {
            double fahrenheit = (celcius * 9.0 / 5.0) + 32;
            System.out.println(celcius + " ^C   = " + fahrenheit + " ^F");
            celcius++; 
        } 
        while (celcius <= 30); 
    }
}