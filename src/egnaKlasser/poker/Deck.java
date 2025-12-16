package egnaKlasser.poker;

import java.util.Collections;
import java.util.LinkedList;

public class Deck {
    private final LinkedList<Card> cards;

    // Knep: alt-in
    // Verktyg för att generera saker t.ex. konstruktorer

    public Deck() {
        cards = new LinkedList<>();
        for (int i = 0; i<4; i++){
            for (int j = 1; j <=13 ; j++) {
                Card c = new Card(j,i);
                cards.add(c);

            }
        }
    }

    // En metod för at blanda kortleken:
    public void shuffle(){
        Collections.shuffle(cards);
    }

    public Card dealACard(){
        return cards.poll();
    }

    // En metod som returnerar n st kort:
    public Card[] deal(int n){
        Card[] hand = new Card[n];
        for (int i = 0; i < n; i++) {
            hand[i] = cards.poll();
        }
        return hand;
    }


}
