package arrayer;

import java.util.Arrays;

public class MetodenSplit {
    public static void main(String[] args) {
        /*
        Ibland vill man dela upp en string i olika delar.
        T.ex. Lars, Anton, Delina, Arvid, Mohamed
        Då är split perfekt!
         */
        String text = "Lars,Anton,Delina,Arvid,Mohamed";
        String[] namn = text.split(",");
        System.out.println(namn[2]);
        System.out.println(Arrays.toString(namn));
        System.out.println(namn.length);
    }

}
