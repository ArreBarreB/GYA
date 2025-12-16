package craps;

public class Spelet {
    public static void main(String[] args) {
        Spelet game = new Spelet();
        game.play();

    }

    public void play() {
        Dice d = new Dice();

        int dice1 = d.roll();
        int dice2 = d.roll();
        int sum = dice1 + dice2;

        System.out.println("Första kastet: " + dice1 + " + " + dice2 + " = " + sum);

        if (sum == 7 || sum == 11){
            System.out.println("Du vann!");
            return;
        }

        if (sum == 2 || sum == 3 || sum == 12){
            System.out.println("Du förlorade!");
            return;

        }

        int point = sum;
        System.out.println("Dina poäng är: " + point);

        while (true) {
            dice1 = d.roll();
            dice2 = d.roll();
            sum = dice1 + dice2;

            System.out.println("Nytt kast: " + dice1 + " + " + dice2 + " = " + sum);
            if (sum == 7 || sum == 11){
                System.out.println("Du slog 7 eller 11! Du vann!");
                break;
            }
            if (sum == 2 || sum == 3 || sum ==12 ){
                System.out.println("Du slog 2, 3 eller 12. Du förlorade");
                break;

            }
        }
    }



}
