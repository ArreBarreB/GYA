package Inledning;

public class Text {
    public static void main(String[] args) {
        int heltalet; // deklarerar en heltalsvariabel
        String namn; // deklarerar en text-variabel
        // Vi lägger in ett värde:
        namn = "Rosendal";
        // Texten (innehållet) skrivs alltid mellan "..."
        // Vi anropar en metod som finns i String som räknar antalet bokstäver:
        int antal = namn.length();
        System.out.println(antal);
        System.out.println(namn.indexOf("dal"));
    }
}
