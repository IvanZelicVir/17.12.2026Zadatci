import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi tekst:");
        String tekst = sc.nextLine();

        String[] rijeci = tekst.trim().split("\\s+");

        String rezultat = "";
        for (int i = rijeci.length - 1; i >= 0; i--) {
            rezultat = rezultat + rijeci[i];
            if (i > 0) {
                rezultat += " ";
            }
        }

        System.out.println(rezultat);

        sc.close();
    }
}