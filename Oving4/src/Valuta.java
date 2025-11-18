//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Valuta {
    private String navn;
    private double kurs;

    public Valuta(String navn, double kurs) {
        this.navn = navn;
        this.kurs = kurs;
    }

    public static void main(String[] args) {
        Valuta dollar = new Valuta("Dollar", 9.96);
        Valuta euro = new Valuta("Euro", 11.76);
        Valuta sek = new Valuta("SEK", 1.06);

        Scanner scanner = new Scanner(System.in);

        int choice;
        float penger;

        System.out.println("Valutakalulator!");
        System.out.println("1. Dollar");
        System.out.println("2. Euro");
        System.out.println("3. SEK");
        System.out.println("4. Exit");

        choice = scanner.nextInt();

        while (choice < 0 || choice > 4) {

            System.out.println("Du må velge et alternativ mellom 1 og 4!");
            choice = scanner.nextInt();
        }

        if (choice == 4) {
            System.out.println("Takk for at du brukte valutakalulatoren!");
            System.exit(0);
        }

            System.out.println("Hvor mye penger vil du konvertere til NOK?");
            penger = scanner.nextFloat();

            switch (choice) {
                case 1:
                    System.out.println(penger + " " + dollar.navn + " omgjort til NOK er: " + (dollar.kurs * penger));
                    System.out.println("Takk for at du brukte valutakalulatoren!");
                    break;

                case 2:
                    System.out.println(penger + " " + euro.navn + " omgjort til NOK er: " + (euro.kurs * penger));
                    System.out.println("Takk for at du brukte valutakalulatoren!");
                    break;

                case 3:
                    System.out.println(penger + " " + sek.navn + " omgjort til NOK er: " + (sek.kurs * penger));
                    System.out.println("Takk for at du brukte valutakalulatoren!");
                    break;

            }
        }
    }






