import java.util.*;

public class Oppgave2 {

    MenyRegister menyReg = new MenyRegister();
    Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Oppgave2 op = new Oppgave2();
        op.data();
        while (true) {
            op.visMeny();
        }
    }

    public void data() {
        menyReg.nyRett("Burger","Middag",60.0,"...");
        menyReg.nyRett("Spaghetti","Middag",30.0,"...");
        menyReg.nyRett("Havregrøt","Frokost",10.0,"...");
    }

    public void visMeny() {
        System.out.println("Velkommen til menyregisteret!");
        System.out.println("1. Registerer en ny rett.");
        System.out.println("2. Finn en rett ved å bruke navnet på retten");
        System.out.println("3. Finn alle retter av en type");
        System.out.println("4. Registrer en ny meny");
        System.out.println("5. Finn alle menyer innenfor to priser");

        int menyInput = Integer.parseInt(scanner.nextLine());

        switch (menyInput) {
            case 1:
                nyRett();
                break;
            case 2:
                finnRettMedNavn();
                break;
            case 3:
                finnRetterMedTypen();
                break;
            case 4:
                nyMeny();
                break;
            case 5:
                finnMenyerInnenforPris();
                break;
            default:
                System.out.println("Du må skrive et tall mellom 1 og 5");
                break;

        }
    }

    public void nyRett() {


        System.out.println("Skriv inn navnet på den nye retten: ");
        String navn = scanner.nextLine();

        System.out.println("Skriv inn typen til den nye retten: ");
        String type = scanner.nextLine();

        System.out.println("Skriv inn prisen til den nye retten: ");
        double pris = Double.parseDouble(scanner.nextLine()); // <-- Les pris som tekst og konverter

        System.out.println("Skriv inn oppskriften til den nye retten: ");
        String oppskrift = scanner.nextLine();

        Rett nyRett = menyReg.nyRett(navn, type, pris, oppskrift);
        System.out.println("Den nye retten din er: ");
        System.out.println(nyRett.toString());
    }

    public void finnRettMedNavn() {

        System.out.print("Navn: ");
        String navn = scanner.nextLine();
        ArrayList<Rett> retter = menyReg.finnRett(navn);
        if (!retter.isEmpty()) {
            for (Rett rett : retter) {
                System.out.println(rett.toString());
            }
        } else {
            System.out.println("Fant ingen retter som heter " + navn);

        }
    }

    public void finnRetterMedTypen() {
        System.out.print("Type: ");
        String type = scanner.nextLine();
        ArrayList<Rett> retter = menyReg.finnRetterAvType(type);
        if (!retter.isEmpty()) {
            for (Rett rett : retter) {
                System.out.println(rett.toString());
            }
        } else {
            System.out.println("Fant ingen retter av type " + type);

        }
    }

    public void nyMeny() {
        boolean ferdig = false;
        ArrayList<Rett> Retter = new ArrayList<>();

        String alleRetter = "";
        for (Rett rett : Retter) {
            if (!Retter.isEmpty()) {
                alleRetter = alleRetter + ",";
            }
            alleRetter += rett.toSmallString();
        }
        System.out.println("Registrerte retter:");
        System.out.println(alleRetter);

        while (!ferdig) {
            if (Retter.isEmpty()) {
                System.out.println("Skriv inn navn på en rett som skal være med i menyen");
            } else {
                System.out.println("Tast 1 for å registrere menyen eller skriv inn navnet på en rett som skal være med");
            }

            String navn = scanner.nextLine();
            if (navn.equals("1")) {
                ferdig = true;
            } else {
                ArrayList<Rett> nyRett = menyReg.finnRett(navn);
                if (!nyRett.isEmpty()) {
                    Retter.add(nyRett.getFirst());
                    System.out.println(navn + " Ble lagt til i menyen");
                } else {
                    System.out.println("Fant ingen rett som heter " + navn);
                }
            }
        }

        System.out.println("Den nye menyen er registrert");
        menyReg.nyMeny(Retter);
    }

    public void finnMenyerInnenforPris() {
        System.out.println("Skriv inn nedre prisgrense: ");
        int nedre = Integer.parseInt(scanner.nextLine());
        System.out.println("Skriv inn øvre prisgrense");
        int øvre = Integer.parseInt(scanner.nextLine());

        ArrayList<Meny> menyer = menyReg.finnMenyerMedPris(nedre, øvre);
        if (menyer.isEmpty()) {
            System.out.println("Fant ingen menyer innenfor det gitte prisintervallet!");
        } else {
            System.out.println("Menyer med pris mellom " + nedre + " og " + øvre);
            for (int i = 0; i < menyer.size(); i++) {
                System.out.println("Meny nr " + (i + 1) + ":");
                System.out.println(menyer.get(i).toString());
            }
        }

    }
}


