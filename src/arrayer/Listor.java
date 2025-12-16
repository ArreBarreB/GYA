package arrayer;

import java.util.LinkedList;

public class Listor {
    public static void main(String[] args) {
        /*
        Ungefär som en array men några viktiga skillnader:
        - array: statisk storlek, kan ej ändras
        - lista: storleken ändras dynamiskt när man lägger till och tar bort.
                 Bestäms alltså ej i förväg.
        - I en lista är det mycket enkelt att t.ex. lägga till, ta bort, söka osv.
        Det finns några olika typer av listor:
        länkad lista, array lista, och nån mer
        Vi kan just nu nöja oss med länkad lista!
        */

        LinkedList<String> namnlista= new LinkedList<>();
        // några viktiga metoder i klassen LinkedList:
        // add, remove, size, pollFirst, polllast
        // Lägg till 5 namn!
        namnlista.add("Arvid");
        namnlista.add("Elot");
        namnlista.add("Isla");
        namnlista.add("Elvis");
        namnlista.add("Bob");
        // skriv ut storleken
        System.out.println(namnlista.size());
        // ta bort och skriv ut första namnet
        System.out.println(namnlista.pollFirst());
        // skriv ut listan
        System.out.println(namnlista);
        // hämta och skriv ut tredje namnet
        System.out.println(namnlista.get(2));
        // OBS get hämtar men låter den vara
        System.out.println(namnlista);
    }
}
