import java.util.ArrayList;

public class EiendomRegister {

    private static ArrayList<Eiendom> eiendommer;

    public EiendomRegister() {
        eiendommer = new ArrayList<>();
    }

    public Eiendom nyEiendom(int kommuneNummer,
                          String kommuneNavn,
                          int gnr,
                          int bnr,
                          String bruksnavn,
                          double areal,
                          String eier) {

        Eiendom nyEiendom = new Eiendom(kommuneNummer, kommuneNavn, gnr, bnr, bruksnavn, areal, eier);
        eiendommer.add(nyEiendom);
        return nyEiendom;
    }

    public int getAntallEiendommer() {
        return eiendommer.size();
    }

    public ArrayList<Eiendom> finnEiendom(int kommuneNummer, int gnr, int bnr) {
        ArrayList<Eiendom> eiendomArr = new ArrayList<>();
        for (Eiendom eiendom : eiendommer) {
            if (eiendom.getKommuneNummer() == kommuneNummer && eiendom.getGnr() == gnr && eiendom.getBnr() == bnr) {
                eiendomArr.add(eiendom);
            }
        }
        return eiendomArr;
    }

    public double gjennomsnittsAreal() {
        double sumAreal = 0;
        for (Eiendom eiendom : eiendommer) {
            sumAreal += eiendom.getAreal();
        }
        return sumAreal / eiendommer.size();
    }

    public ArrayList<Eiendom> finnEiendomMedGnr(int gnr) {
        ArrayList<Eiendom> gnrArr = new ArrayList<>();
        for (Eiendom eiendom : eiendommer) {
            if (eiendom.getGnr() == gnr) {
                gnrArr.add(eiendom);
            }
        }
        return gnrArr;
    }

    public String toString() {
        StringBuilder text = new StringBuilder();
        for (Eiendom eiendom : eiendommer) {
            text.append(eiendom.toString());
            text.append("--------------------" + "\n");
        }
        return text.toString();
    }
}
