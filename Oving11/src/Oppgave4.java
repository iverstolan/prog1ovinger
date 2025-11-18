import java.util.ArrayList;
import java.util.Scanner;

public class Oppgave4 {

    EiendomRegister eiendomReg = new EiendomRegister();
    Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Oppgave4 op = new Oppgave4();
        op.testData();

        while (true) {
            op.visMeny();
        }

    }

    public void testData() {
        eiendomReg.nyEiendom(2500, "Tynset", 11, 12, "", 300.0, "Iver");
        eiendomReg.nyEiendom(2500, "Tynset", 13, 14, "", 225.0, "Iver");
        eiendomReg.nyEiendom(7047, "Trondheim", 45, 67, "Nidarosdommen", 4750.0, "Harald");
    }

    public void visMeny() {
        System.out.println("Velkommen til eiendomsregisteret!");
        System.out.println("1. Registrer en ny eiendom");
        System.out.println("2. Skrive ut alle registrerte eiendommer");
        System.out.println("3. Søk etter eiendom med eiendomsID");
        System.out.println("4. Regn ut og vise gjennomsnittsarealet av eiendommer");
        System.out.println("9. Avslutt programmet");

        int menyInput = Integer.parseInt(input.nextLine());

        switch (menyInput) {
            case 1:
                nyEiendom();
                break;
            case 2:
                skrivUtAlle();
                break;
            case 3:
                søkMedId();
                break;
            case 4:
                snittAreal();
                break;
            case 9:
                System.out.println("Takk for at du brukte eiendomsregisteret!");
                System.exit(0);
        }
    }

    public void nyEiendom() {
        System.out.println("Skriv inn eieren til eiendommen:");
        String eier = input.nextLine();

        System.out.println("Skriv inn navnet på kommunen til eiendommen:");
        String kommuneNavn = input.nextLine();

        System.out.println("Skriv in kommunenummeret til kommunen:");
        int kommuneNummer = Integer.parseInt(input.nextLine());

        System.out.println("Skriv inn gårdsnummeret til eiendommen:");
        int gnr = Integer.parseInt(input.nextLine());

        System.out.println("Skriv inn bruksnummeret til eiendommen:");
        int bnr = Integer.parseInt(input.nextLine());

        System.out.println("Skriv inn bruksnavnet til eiendommen:");
        System.out.println("Hvis det ikke har noe navn, trykk enter");
        String bruksnavn = input.nextLine();

        System.out.println("Skriv inn arealet til eiendommen");
        double areal = Double.parseDouble(input.nextLine());

        Eiendom nyEiendom = eiendomReg.nyEiendom(kommuneNummer, kommuneNavn, gnr, bnr, bruksnavn, areal, eier);
        System.out.println("Den nye registrerte eiendommen er: ");
        System.out.println(nyEiendom.toString());

    }

    public void skrivUtAlle() {
        System.out.println(eiendomReg.toString());
    }

    public void søkMedId() {
        System.out.println("Skriv inn kommunenummeret på eiendommen:");
        int kommuneNummer = Integer.parseInt(input.nextLine());

        System.out.println("Skriv inn gårdsnummeret på eiendommen:");
        int gnr = Integer.parseInt(input.nextLine());

        System.out.println("Skriv inn bruksnummeret på eiendommmen:");
        int bnr = Integer.parseInt(input.nextLine());

        ArrayList<Eiendom> arr = eiendomReg.finnEiendom(kommuneNummer, gnr, bnr);
        if (!arr.isEmpty()) {
            for (Eiendom eiendom : arr) {
                System.out.println(eiendom.toString());
            }
        } else {
            System.out.println("Fant ingen eiendommer med denne ID-en!");
        }
    }

    public void snittAreal() {

        double snittAreal = eiendomReg.gjennomsnittsAreal();

        System.out.println("Snittarealet av alle registrerte eiendommer er " + snittAreal + " kvadratmeter");
    }
}



