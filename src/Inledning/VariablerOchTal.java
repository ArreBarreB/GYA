package Inledning;

public class VariablerOchTal {
    // Så här skriver man en kommentar!
    // Detta hoppas över vid kompilering
    // Detta är bara information till programmeraren!
    // Men så lite som möjligt
    // Smarta variabelnamn gör att kommentarer
    // ofta inte behövs
    /*
    Om man har en lång kommentar på flera rader använda detta sätt
     */
    public static void main(String[] args) {
        // Variabler
        // Mycket viktigt, används hela tiden
        // Det kan vara tal, text, bokstäver, fönster, knappar, listor, mm.
        // Java är mycket noga med att man talar om vilken typ av data som ska sparas vid en variabel

        // Vi skapar några heltalsvariabler:
        byte x = 27;
        // Byte: heltal med 1 byte
        short y = 1000;
        // Short: heltal med 2 bytes
        int z = 234000;
        // int: heltal med 4 byte
        long a = 1243253546425435898L;
        // long: heltal 8 bytes (markeras med avslut L)

        // OBS: Man brukar alltid använda int

        /*
        Decimaltal:
        Grundpotensform: a * 10^b
        Kallas flyttal
        Engelska: Float (avslutas med ett f)
        med dubbel noggranhet: double
        OBS: man brukar använda double
         */
        float pi = 3.1415f;
        double bolzmann = 5.67e-8;
        // float: 4 bytes
        // double: 8 bytes
        System.out.println("pi mult med bolzmann: " + pi * bolzmann);

        // Två ytterligare datatyper:
        // Tecken (tex en bokstav) och sant/falskt
        // De heter char respektive boolean
        // Ex:
        char c; // En deklarering
        c= 'b'; // En tilldelning
        c= 'a';
        char minbokstav = 'm'; // Initiering
        // Initiera en variabel med valfirtt namn som har värdet sant
        boolean Brynäs = true;

        /*
        Alltså att kunna nu:
        Heltal: int
        Decimaltal: double
        Tecken: char
        Sant/falskt: boolean

        orden: deklarera, tilldela, initiera


         */
        System.out.println("Tecknet i variabeln:"+c);
        // ändra så "b" skrivs ut, utan att skriva b i koden
        System.out.println("Tecknet i variabeln:"+(char)(c+4));
        // char för att få en karaktär, c=a a+4 bokstäver efter= e
    }


}
