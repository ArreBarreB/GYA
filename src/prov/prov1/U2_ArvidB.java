package prov.prov1;

import java.util.Scanner;

public class U2_ArvidB {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Skriv en mening:");
        String text = input.nextLine();
        int längd = text.length();
        int halva = text.indexOf(längd);
        String mening = text.substring(halva/2, Integer.MAX_VALUE);
        System.out.println(mening);



    }
}
