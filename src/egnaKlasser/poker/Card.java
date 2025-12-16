package egnaKlasser.poker;

public class Card {
    private final int value;
    private final int suit;
    private final String[] suits =
            {"Ruter", "Spader", "Klöver", "Hjärter"};
    // final betyder att efter att det fått ett värde ska det inte kunna ändras
    //Ej obligatoriskt med final men lämpligt. Private dock: alltid!

    public Card (int value, int suit){
        // This betyder att det som hör till klassen dvs medlemsvariabeln
        // Finns det ingen konflikt behövs den inte.
        this.value =value;
        this.suit = suit;
    }

    // Om man skriver ut ett objekt i Java: Java letar automatiskt efter en metod med namnet
    // "toString"
    // Vi skriver denna metod


    public String toString() {
        String valueString = String.valueOf(value);
        if(value == 11) valueString = "Kn";
        if(value == 12) valueString = "D";
        if(value == 13) valueString = "K";
        if(value == 1) valueString = "A";

        return suits[suit] + " " + valueString;

    }

    public int getValue() {
        return value;
    }
}
