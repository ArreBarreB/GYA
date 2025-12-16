package prov.prov1;

import java.util.Scanner;

public class ArvidB_U2 {
    public static void main(String[] args) {
        //a
        Scanner input = new Scanner(System.in);
        System.out.println("Var vänligen och skriv en valfri text med endast små bokstäver:");
        String text = input.nextLine();
        //b
        int längd = text.length();
        System.out.println("Så här långt var ditt meddelande:"+längd+" stycken tecken");
        //c
        char första = text.charAt(0);
        System.out.println("Din första bokstav var: "+första);
        //d

        //e
        String konstig = "q";
        if (text.contains(konstig));{
            System.out.println("q är en konstig bokstav!");
        }
        //f

    }
}
