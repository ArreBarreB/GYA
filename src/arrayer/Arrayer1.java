package arrayer;

import java.util.Arrays;

public class Arrayer1 {
    public static void main(String[] args) {
        //Antag att vi vill spara och hantera 10 stycken provresultat
        // Poäng för 10 elever:
        // 4 43 2 14 18 13 23 42 11 0
        // Dåligt sätt:
        int elev1= 4;
        int elev2= 43;
        // osv...
        // Vi behöver hantera samlingar av liknande data på smartare sätt
        // Vanliga lösningar:
        // 1 array (alla på rad i minnet, numerat)
        // 2 lista
        // 3 set (alla värden sätts in sorterat direkt )
        // Sällan lämpligt faktiskt
        // 4 map, värdena placeras i en map, med ett sökord.

        // Nu kör vi arrayer!
        int[] resultat =  {4, 43, 2, 14, 18, 13, 23, 42, 11, 0};
        /*
         detta är alltså en rad med 10 heltal
          som sparas efter varandra i minnet
         och numreras med start på noll
         */
        // Vi skriver ut 5e elevens poäng
        System.out.println(resultat[5]);
        // man kan också skapa en array utan innehåll
        // bara tomma platser
        // men man måste alltid ange hur många platser
        int[] resultat2= new int[5];
        // 5 platser! med nr 0, 1, 2, 3, 4,
        // man kan sätta värden så här:
        resultat2[0] = 98;
        resultat2[1] = 8;
        resultat2[2] = 798;
        resultat2[3] = 123;
        resultat2[4] = 1;

        // tvådimensionell array:
        // en array där varje plats innehåller en array
        // 12 platser:
        int[][] dubbel = new int [3][4];

        // Utskrift:
        // 1a med loop
        for (int i = 0; i < resultat.length; i++) {
            System.out.print(resultat[i]+ ", ");
        }
        System.out.println();
        //1b förenklad for-loop
        for (int poäng : resultat) {
            // varje varv har det aktuella värdet
            // namnet poäng
            System.out.print(poäng + " : ");
        }
        System.out.println();

        //2 med en metod i klassen arrays
        System.out.println(Arrays.toString(resultat));

        // TEST! Så här då?
        System.out.println(resultat);
        //Oj. Ger endast en minnesposition, helt oanvändbart

        // a) skapa en array med 10 slumptal mellan 0-100
        int[] slumptal = new int [10];
        for (int i = 0; i<10; i++){
            slumptal[i] = (int) (Math.random()*101);
        }
        // b) skriv ut alla
        // c) skriv sedan ut det största talet
        System.out.println("En array med tio slumptal: " + Arrays.toString(slumptal));

        int summa = 0;
        for (int tal : slumptal) {
            summa+= tal;
        }
        System.out.println("Summa: " + summa);
        System.out.println("Medelvärde: " + (1.0* summa/ slumptal.length));
    }
}
