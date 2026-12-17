import java.util.Scanner;

public class Vj2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Koliko brojeva zelis unjet");

        int n = sc.nextInt();


        int[] brojevi = new int[n];

        for (int i = 0; i < brojevi.length; i++) {

            System.out.println("Unesi " + (i + 1) + ". broj" );
            brojevi[i] = sc.nextInt();
        }

        int najmanji = brojevi[0];
        int najveci = brojevi[0];

        for (int i = 1; i < brojevi.length; i++) {
            if (brojevi[i] < najmanji) {
                najmanji = brojevi[i];
            }
            if (brojevi[i] > najveci) {
                najveci = brojevi[i];
            }
            ;


        }

            System.out.println("MIN " + najmanji);

            System.out.println("MAX " + najveci);




    }
}


