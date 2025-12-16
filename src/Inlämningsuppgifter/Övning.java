package Inlämningsuppgifter;

public class Övning {
    public static void main(String[] args) {
        String skipartey;
        skipartey = "Fein and kanye shop mustaaaard at aldi";

        System.out.println(skipartey);

        // 1a
        int start = skipartey.indexOf(" ");
        System.out.println(skipartey.substring (start));

        // 1b
        int mitten = skipartey.lastIndexOf(" ");
        System.out.println(skipartey.substring(start, mitten));

        // 1c
        String forsta = skipartey.substring(0,start);
        System.out.println(skipartey.replace(forsta, "hej"));

        // 1d
        char tre = skipartey.charAt(2);
        System.out.println(skipartey.replace("a",""+tre));

        // 1e
        char ett = skipartey.charAt(0);
        char sist = skipartey.charAt(skipartey.length()-1);
        System.out.println(sist + skipartey.substring(1,skipartey.length()-1)+ett);


















    }
}
