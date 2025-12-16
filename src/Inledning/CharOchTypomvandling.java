package Inledning;

import java.util.Scanner;

public class CharOchTypomvandling {
    public static void main(String[] args) {
        // En char är egentligen ett tal
        // Talet anger vilket tecken det är enligt unicode-tabellen
        char tecken = 'm';
        /*
        Här sparas alltås egentligen ett tal
        Men java håller koll på det
        ska användas som ett tecken
        om man vill se eller använda talet
        gör en typomvandling
        det gör man med önskad typ i parantes:
         */
        int tal = (char) tecken;
        char bokstavenm = (char) 109;
        System.out.println(tal);
        System.out.println(bokstavenm);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Skriv unicode värde:");
        int input = scanner.nextInt();
        System.out.println((char) input);

        // OBS ibland behövs inte typomvandlingen för det är självklart att det går T.ex
        // chart ill int
        // ofta går det inte t.ex String till int
        boolean b = true;
        // int ettTal = (int) b; // error!!!
    }
}
