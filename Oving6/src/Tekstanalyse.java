import java.util.Arrays;
import java.util.Scanner;
import java.lang.Math;

public class Tekstanalyse {

    static int[] antallTegn = new int[30];
    static String[] bokstaver = new String[]{"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","x","y","z","æ","ø","å"};

    public Tekstanalyse(String input) {
        Arrays.fill(antallTegn, 0);  //Nullstiller tellingen for antall bokstaver
        input = input.toLowerCase(); // Gjør alt om til små bokstaver
        for (int i = 0; i < input.length() ; i++) { //Går gjennom alle karakterer i input strengen

            char indexChar = input.charAt(i);
            boolean erBokstav = false;

            for (int j = 0; j < bokstaver.length; j++) { // Går gjennom alle bokstaver i bokstaver strengen
                if (indexChar == bokstaver[j].charAt(0)) { // Sjekker om en karakter i input strengen er lik en karakter i bokstaver strengen
                    antallTegn[j]++;
                    erBokstav = true;
                }
            }
            if (!erBokstav) {
                antallTegn[29]++;
            }
        }
    }

    public static int getAntallForksjellige () {
        int forskjelligeBokstaver = 0;
        for (int i = 0; i < 29; i++) {
            if (antallTegn[i] > 0) {
                forskjelligeBokstaver++;
            }
        }
        return forskjelligeBokstaver;
    }

    public static int getAntallBokstaver () {
        int antallBokstaver = 0;
        for (int i = 0; i < 29; i++) {
            antallBokstaver+= antallTegn[i];
        }
        return antallBokstaver;
    }

    public static double getProsentIkkeBokstaver () {
        int bokstaver = getAntallBokstaver();
        int ikkeBokstaver = antallTegn[29];

        double sum = bokstaver + ikkeBokstaver;

        return Math.round((ikkeBokstaver / sum) * 100);
    }
    public static int getForekomstBokstav (String bokstav) {
        int forekomstBokstav = 0;
        bokstav = bokstav.toLowerCase();
        for (int j = 0; j < bokstaver.length; j++) {
            if (bokstaver[j].equals(bokstav)) {
                forekomstBokstav = antallTegn[j];
            }
        }
        return forekomstBokstav;
    }

    public static String getFlestForekomster () {
        int hoyest = 0;
        String hoyestbokstav = "";
        for (int i = 0; i < bokstaver.length; i++) {
            String index = bokstaver[i];
            int verdi = getForekomstBokstav(index);
                if (verdi > hoyest) {
                    hoyest = verdi;
                    hoyestbokstav = bokstaver[i];}
                else if (verdi == hoyest) {
                    hoyestbokstav = hoyestbokstav + "," + bokstaver[i];
                }
        }
        return hoyestbokstav;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("Skriv inn teksten du vil analysere (skriv exit for å avslutte):");

            String input = scanner.nextLine();

            if (input.equals("exit")) {
                System.out.println("Avslutter programmet");
                break; }

            System.out.println("Skriv inn en bokstav du vil sjekke antall forekomster av: ");

            String bokstav = scanner.nextLine();

            Tekstanalyse tekstanalyse = new Tekstanalyse(input);

            System.out.println("Antall forskjellige bokstaver: " + getAntallForksjellige());
            System.out.println("Antall bokstaver: " + getAntallBokstaver());
            System.out.println("Ikke bokstaver: " + getProsentIkkeBokstaver() + "%");
            System.out.println("Forekomster av bokstav " + bokstav + ": " + getForekomstBokstav(bokstav));
            System.out.println("Bokstaven(e) som forekommer mest er: " + getFlestForekomster());

        }


    }
}
