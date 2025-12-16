package arrayer;

import java.util.Arrays;
import java.util.LinkedList;

public class Omslagsklasser {
    public static void main(String[] args) {
        /*
        Enkla datatyper: int, double, boolean, char
        Värdet sparas direkt på variabelns minnesplats

        Objekt: Exempel: Scanner, String, arrayer, fönster, ...
        Värdet (dvs själva objektet med allt innehåll) sparas på annat ställe i minnet.
        Variabeln innehåller bara en adress (referens) dit.
        Om en variabel inte ännu fått ett objekt så innehåller den värdet "null".
        (Vanlig orsak till krasch vid körning)


        Ibland måste även enkla datatyper hanteras som objekt! Tex i listor
        Till detta finns så kallade "omslagsklasser"
        De heter likadant med me stor bokstav
        Alltså: Double, Boolean, Integer, Character
        Det finns då också vissa användbara metoder i dessa klasser.

        Tex en array
         */
        //Ex
        double d1= 3.7; //Enkel
        Double d2 = 4.8;// Ett objekt, innehåller ett decimaltal men inte så mycket mer
        //det är alltså en referens till en plats i minnet där ett litet objekt ligger som
        // har talet 4.8 lagrat inuti.
        // En lista med heltal:
        LinkedList<Integer> massatal = new LinkedList<>();
        massatal.add(23);
        massatal.add(67);
        massatal.add(41);
        massatal.add(21);
        massatal.add(null);
        massatal.add(69);
        System.out.println(massatal);
        System.out.println();

        int[] arr = {5,6,7,8};
        bytPlats(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println();

        int a = 100;
        delaMed2(100);
        System.out.println("I main efter metoden: " + a);
        // Det som skickas som parameter till en metod är en kopia!
        // Dvs en kopia av talet om det är en int
        // eller en kopia av adressen om det är ett objekt
    }

    public static void bytPlats (int[] array){
        int först = array[0];
        array[0] = array[1];
        array[1] = först;
        // Retur? Behövs ej!
    }

    public static void delaMed2 (int x){
        x/=2;
        System.out.println("I metoden: "+ x);
    }
}
