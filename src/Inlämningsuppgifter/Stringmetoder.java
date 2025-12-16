package Inlämningsuppgifter;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Stringmetoder {
    // Arvid Björklund
    public static void main(String[] args) {

        // Replace
        String lag;
        lag = "Brynäs IF";
        System.out.print(lag + " hette ett tag ");
        System.out.println(lag.replace("IF", "tigers"));

        // toUpperCase
        System.out.println(lag.toUpperCase());

        // substring
        String sigma = lag.substring(3,6);
        System.out.println(sigma + "a");

        // IndexOf
        String namn;
        namn = "Brynäs";
        System.out.println(namn.indexOf("äs"));

        // Length
        int antal = namn.length();
        System.out.println(antal);

        






    }

}
