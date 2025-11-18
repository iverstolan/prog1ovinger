
public class Eiendom {

    public int kommuneNummer;
    public String kommuneNavn;
    public int gnr;
    public int bnr;
    public String bruksnavn;
    public double areal;
    public String eier;

    public Eiendom(int kommuneNummer,
                   String kommuneNavn,
                   int gnr,
                   int bnr,
                   String bruksnavn,
                   double areal,
                   String eier) {

        this.kommuneNummer = kommuneNummer;
        this.kommuneNavn = kommuneNavn;
        this.gnr = gnr;
        this.bnr = bnr;
        this.bruksnavn = bruksnavn;
        this.areal = areal;
        this.eier = eier;
    }

    public int getKommuneNummer() {return kommuneNummer;}
    public String getKommuneNavn() {return kommuneNavn;}
    public int getGnr() {return gnr;}
    public int getBnr() {return bnr;}
    public String getBruksnavn() {return bruksnavn;}
    public double getAreal() {return areal;}
    public String getEier() {return eier;}

    public String eiendomID() {
        return this.kommuneNummer + "-" + this.gnr + "/" + this.bnr;
    }

    public String toString () {
        return "Eier: " + this.getEier() +"\n"
                + "Kommune: " + this.getKommuneNavn() + "\n"
                + "ID: " + this.eiendomID() + "\n"
                + "Bruksnavn: " + this.getBruksnavn() + "\n"
                + "Areal: " + this.getAreal() + "\n";
    }
}