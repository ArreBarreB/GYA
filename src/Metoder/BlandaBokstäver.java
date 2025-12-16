package Metoder;

import java.util.Arrays;

public class BlandaBokstäver {
    public static void main(String[] args) {
        for (int ii = 0; ii<20; ii++){
            String ord = "manfred";
            System.out.println(blandaInuti(ord));
            String mening = "Manfred bor typ i Utah";
            String[] allaOrd = mening.split(" ");
            for (String s : allaOrd)
                System.out.print(blandaInuti(s) + " ");
        }
    }
public static String blandaInuti (String ord){
    char[] arr = ord.toCharArray();
        for (int i = 1; i < arr.length - 2; i++) {
        int j = i + (int) (Math.random() * (arr.length - 1 - i));
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    return String.valueOf(arr);
}}
