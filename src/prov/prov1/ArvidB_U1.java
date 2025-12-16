package prov.prov1;

import javax.swing.*;
import java.sql.SQLOutput;
import java.util.Scanner;

public class ArvidB_U1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Skriv ett heltal:");
        int tal = input.nextInt();
        System.out.println("Du skrev talet:"+tal);
        double summa = tal / 2.0;
        System.out.println(tal+" delat med 2 är "+summa);

        if (tal>100.0) {
            System.out.println("större");
        }

        else {
            System.out.println("mindre");
        }








    }



}
