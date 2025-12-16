package Inledning;

public class TilldelandeOperatorer {
    public static void main(String[] args) {
        /*
        Ofta vill man uppdatera värdet på en variabel
        Oftast heltal
        Vanligast kanske att öka med 1
         */
        int x = 7;
        // Långt skirvsätt om vi vill öka med 3:
        x= x+3;
        System.out.println(x);
        // Kort skrivsätt (och såhär ska vi jobba)
        x += 3;
        System.out.println(x);
        x *=4;
        System.out.println(x);
        // Div m 2:
        x /=2;
        // Och resten
        x %=9;
        System.out.println(x);

        /*
        OBS OBS
        Den vanligaste av alla är att öka med 1
        Har ett eget skrivsätt, nämligen ++
         */
        x++;
        System.out.println(x);
        // Följande är (nästan) samma sak:
        ++x;
        System.out.println(x);
        // Det finns även
        x--;
        System.out.println(x);
    }



}
