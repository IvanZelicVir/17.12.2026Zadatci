import java.util.Scanner;

public class oib {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi OIB:");
        String oib = sc.nextLine().trim();

        boolean sveZnamenke = true;
        for (int i = 0; i < oib.length(); i++) {
            if (!Character.isDigit(oib.charAt(i))) {
                sveZnamenke = false;
            }
        }

        if (oib.length() != 11) {
            System.out.println("OIB mora imati 11 brojevas.");
        } else if (!sveZnamenke) {
            System.out.println("OIB smije imat samo brojeve.");
        } else {
            int ostatak = 10;

            for (int i = 0; i < 10; i++) {
                int znamenka = oib.charAt(i) - '0';

                ostatak = ostatak + znamenka;
                ostatak = ostatak % 10;
                if (ostatak == 0) {
                    ostatak = 10;
                }
                ostatak = ostatak * 2;
                ostatak = ostatak % 11;
            }

            int kontrolna = 11 - ostatak;
            if (kontrolna == 10) {
                kontrolna = 0;
            }

            int zadnjaZnamenka = oib.charAt(10) - '0';

            if (kontrolna == zadnjaZnamenka) {
                System.out.println("OIB je valjan.");
            } else {
                System.out.println("OIB nije valjan.");
            }
        }

        sc.close();
    }
}