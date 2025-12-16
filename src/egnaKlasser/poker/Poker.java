package egnaKlasser.poker;

import java.util.Arrays;

public class Poker {
    private Deck deck;
    // Från och med nu;
    // Main används endast till att starta programmet, typ en rad.
    public static void main(String[] args) {
        new Poker();
    }

    public Poker (){
         deck = new Deck();
       startGame();

    }

    public void startGame(){
        // Hittils: Vi drar fem kort och kollar om vi fick par, det är allt.
        deck.shuffle();
        Card[] hand = deck.deal(5);
        System.out.println(Arrays.toString(hand));
        if (hasPair(hand)) System.out.println("PAR!");
        else System.out.println("Nej tyvärr inget par");
    }

    // En metod som kollar om man fick par:

    public boolean hasPair(Card[] hand){
        for (int i = 0; i < hand.length-1; i++) {
            for (int j = i+1; j < hand.length; j++) {
                if (hand[i].getValue() == hand [j].getValue()) return true;
            }
        }
        return false;
    }

}
