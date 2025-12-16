package Inledning;

import java.util.Scanner;

public class ProcentOperatorn {
    public static void main(String[] args) {
        // Vid heltalsdivision:
        // Kvoten:
        System.out.println(100/13);
        // Resten:
        System.out.println(100%13);
        // Alltså med & tecknet

        Scanner scanner = new Scanner(System.in);
        System.out.println("Skriv ett heltal: ");
        int tal = scanner.nextInt();
        // Skriv om det är udda eller jämnt
        if (tal%2 == 0) System.out.println("Jämnt");
        else System.out.println("Udda!");

        // Nästa:
        // Skriv in ditt födeledatum, 6 siffror
        // scanner.nextLine();
        System.out.println("Skriv ditt födelsedatum: ");
        int birthDate = scanner.nextInt();
        System.out.println("Du skrev " + birthDate);
        // Skriv ut månaden
        // Tex 070213 så skrivs 2 ut
        System.out.println("Månad och dag: "+ birthDate%10000);
        System.out.println("Månad: " + (birthDate%10000)/100);
    }
}
