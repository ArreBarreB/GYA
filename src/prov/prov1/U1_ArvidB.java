package prov.prov1;

public class U1_ArvidB {
    public static void main(String[] args) {


        for (int i = 100; i >= 0; i -= 10) {
            System.out.println(i + ": hej");
        }

        double ränta= 100;
        int år= 0;
        while (ränta<200){
            ränta = ränta *1.015;
            år++;
            System.out.println("Antal år: "+år);

        }
        // kan ingen i på c.
    }
}
