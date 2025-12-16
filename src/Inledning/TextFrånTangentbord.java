package Inledning;


import java.util.Scanner;

public class TextFrånTangentbord {
    public static void main(String[] args) {
        // Vi skapar ett objekt av klassen Scanner
        // (Finns i Java)
        Scanner scanner = new Scanner(System.in);
        /*
        Användbara metoder:
        nextLine
        nextInt
        nextDouble, osv
        även hasNext mfl...
         */

        String input = scanner.nextLine();
        System.out.println("Du Skrev: " + input);
        System.out.print("Skriv din ålder: ");
        int ålder = scanner.nextInt();
        System.out.println("Aha, du är " + ålder);


    }
}
