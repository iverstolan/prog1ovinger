import java.util.Scanner;

public class Oving8 {



    public static void main(String[] args) {
        Person Knut = new Person("Knut", "Knudsen", 2002);

        ArbTaker en = new ArbTaker(Knut, 1, 2020, 35000, 30 );

        /*
        System.out.println(en.allInfo());

        System.out.println(en.printNavn());
        System.out.println(en.alder());
        System.out.println(en.ansiennitet());
        System.out.println(en.ansiennitetSjekk(6));
        System.out.println();

        System.out.println(en.bruttoLoenn());
        System.out.println(en.maanedsTrekk());
        System.out.println(en.aarligSkatt()); */

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Velkommen til arbeidstakerportalen!");
            System.out.println("1. Skriv ut din info");
            System.out.println("2. Endre månedslønn");
            System.out.println("3. Endre Skatteprosent");
            System.out.println("4. Endre ansiennitet");
            System.out.println("5. Avslutt programmet");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.println(en.allInfo());
                    break;

                case 2:
                    System.out.println("Skriv inn din nye månedslønn");
                    double nyLoenn =  scanner.nextInt();
                    en.setMaanedsLoenn(nyLoenn);
                    System.out.println("Din nye månedslønn er: " + en.getMaanedsLoenn());
                    System.out.println("Dette gir årlig brutto på: " + en.bruttoLoenn());
                    System.out.println("Dette gir månedstrekk på: " + en.maanedsTrekk() + " og årlig skatt på: " + en.aarligSkatt());
                    break;

                case 3:
                    System.out.println("Skriv inn din nye skatteprosent:");
                    double nySkatt = scanner.nextInt();
                    en.setSkatteProsent(nySkatt);
                    System.out.println("Din nye skatteprosent er: " + en.getSkatteProsent());
                    System.out.println("Dette gir månedstrekk på: " + en.maanedsTrekk() + " og årlig skatt på: " + en.aarligSkatt());
                    break;

                case 4:
                    System.out.println("Hvilket år begynte du å jobbe i bedriften?");
                    int nyttAar = scanner.nextInt();
                    en.setAnsettelsesAar(nyttAar);
                    System.out.println("Dette gir deg en ansiennitet på: " + en.ansiennitet());
                    break;

                case 5:
                    System.out.println("Takk for at du brukte arbeidstakerportalen!");
                    System.exit(0);
            }

        }

    }
}
