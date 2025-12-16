package arrayer;

import java.util.Arrays;

public class TeckenArray {
    public static void main(String[] args) {
        /*
        ibland kan java skapa en array automatiskt åt oss
        t.ex. string till en array med tecken
        praktiskt om man vill göra saker med bokstäverna
        Då används string-metoden toCharArray
         */
        String ord = "defenestration";
        // Till array
        char[] allatecken = ord.toCharArray();
        System.out.println(allatecken[5]);
        System.out.println(allatecken.length);
        System.out.println(Arrays.toString(allatecken));
        // 1 Skriv ut ordet baklänges mha arrayen
        // 2 Byt plats på andra och tredje bokstaven
        // 3 Blanda alla bokstäver utom första och sista och skriv ut

        for (int i = allatecken.length - 1; i>=0; i--){
            System.out.print(allatecken[i]);
        }
        System.out.println(" ");

        char temp = allatecken[1];
        allatecken[1]=allatecken[2];
        allatecken[2]= temp;
        System.out.println(Arrays.toString(allatecken));


        allatecken= new char[]{'a', 'b', 'c', 'd', 'e', 'f',};
        for (int i = 1; i<allatecken.length-1; i++) {
            int nyplats = (int) (Math.random()*(allatecken.length-2)) +1;
            char c = allatecken[i];
            allatecken[i]=allatecken[nyplats];
            allatecken[nyplats]=c;
        }
        System.out.println(allatecken);
        // 4
        int[] tal = new int[10];
        for (int i = 0; i<tal.length; i++){
            tal[i]=20+3*i;
        }











    }
}
