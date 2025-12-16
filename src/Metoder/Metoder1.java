package Metoder;

public class Metoder1 {
    public static void main(String[] args) {
        // Testa av vår metod:
        double volymen = konVolym(2.8,13);
        System.out.println("Volymen på en kon med r=2,8 och h=13 blir: " + volymen);
        System.out.println();

        int yVärdet= yVärde(2);
        System.out.println("Y värdet om x är 2 är: " + yVärdet);
        System.out.println();


        System.out.println("Hej, hur många a är det i denna text: " + (antalA(" Hej, hur många a är det i denna text")));
        System.out.println();

        
    }
        /*
        En egen metod skriver man så här:
        1 Åtkomlighet (private eller public)
        2 static (alltid! mer om varför senare)
        3 returtyp
        4 metodens namn
        5 parametrar i parantes
          (inklusive typ, flera separeras med komma)
          6 Själva koden, ev avslut med return
         */
    // En metod som beräknar volymen på en kon:
    // OBS!!!!!!!!!! Ska inte vara i main!
    // Main är en metod. Inte metod i metod tack

    public static double konVolym (double radie, double höjd){
        // Här inne är radie och höjd helt användbara som variabler
        // Men ingen annanstans!
        double volym= 3.14 * radie * radie * höjd / 3;
        return volym;



    }

    // Upg 1:
    public static int yVärde (int x){
        int y = x^2 -5*x + 9;
        return y;
    }

    // Upg 2
    public static int antalA (String text){
        int antal = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == 'a' || text.charAt(i) == 'A'){
                antal++;
            }

        }
        return antal;
    }

    // Upg 3
    public static int [] bytFörstaOchSista ( int[] array){
        int första = array[0];
        array[0] = array[array.length-1];
        array[array.length-1] = första;
        return array;

    }


}


