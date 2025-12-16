package Inledning;

public class Slumptal {
    public static void main(String[] args) {
        // Vi använder flöjande i klassen Math:
        double slumptal = Math.random();
        System.out.println(slumptal);
        // Använd denna! Ej Random.
        //1. skapa ett slumpmässigt decimaltal mellan 0 och 50:
        System.out.println(50*Math.random());
        //2. skriv ut 20 slumptal mellan 80 och 100
        for (int i = 0; i<100; i++){
            int tal = (int) (20*Math.random());
            System.out.println(tal+' ');
        }


    }
}
