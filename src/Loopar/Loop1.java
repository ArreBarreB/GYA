package Loopar;

public class Loop1 {
    public static void main(String[] args) {
        /*
        Ofta måste kodrader köras om och om igen: en loop
        Finns två huvudtyper:
        1  for-loop: ett bestämt antal gånger
        2 while-loop: tills ett villkor uppfylls
         */
        // Vi börjar med for-loop
        // Skrivs såhär
        // Utskrift av ett namn 5 gånger
        for (int i = 0; i<5 ; i++){
            System.out.println("Arvid");
        }
        // Alltså i parantesen:
        // 1 en variabel som räknar och får ett startvärde
        // 2 villkor för att forstätta
        // 3 hur ska räknaren ändras efter varvet

        for (int i = 6; i<100; i += 33){
            System.out.print("HEJ ");
        }

        // 3 ggr: 6, 39, 72.

        // variabeln i kan användas i loopen:
        for (int i = 0; i<50; i += 2){
            System.out.print(i+",");
        }

        String text = "Antag att vi skriver ut värdet på x efter varje rad. Vad blir det? Obs uppgifterna hänger ihop. Varje svar beror på föregående. Tänk ut först och prova sen:";
        int antalA = 0;
        // Räkna ut antal 'a' i texten
        for (int i = 0; i<text.length() ;i++){
       if (text.charAt(i) == 'a') antalA++;
        }
        System.out.println();
        System.out.println("antalet blev " + antalA);



    }


}
