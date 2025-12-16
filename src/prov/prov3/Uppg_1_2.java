package prov.prov3;

public class Uppg_1_2 {
    public static void main(String[] args) {

        System.out.println("Arvid");

        int[] hundra = new int[100];

        hundra[0] = 3002;
        hundra[1] = 3015;
        hundra[2] = 3028;
        hundra[3] = 3041;

        int första = hundra[0];
        hundra[0] = hundra[hundra.length-1];
        hundra[hundra.length-1] = första;







       int valueY = yValue(5);
        System.out.println("Y värdet: " + valueY);


    }

    public static int yValue(int x){

        int y = (3*x)^2 - 8*x + 3;
        if (y<0) return 0;
        return y;
    }
}
