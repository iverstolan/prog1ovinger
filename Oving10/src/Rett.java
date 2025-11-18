import java.util.*;

public class Rett {

    String navn;
    String type;
    Double pris;
    String oppskrift;

    public Rett(String navn, String type, Double pris, String oppskrift) {
        this.navn = navn;
        this.type = type;
        this.pris = pris;
        this.oppskrift = oppskrift;
    }

    public String getNavn() {
        return navn;
    }

    public String getType() {
        return type;
    }

    public Double getPris() {
        return pris;
    }

    public String getOppskrift() {
        return oppskrift;
    }

    public String toString() {
        return "Navn: " + this.getNavn() + ", type: " + this.getType() + ", pris: " + this.getPris() + ", oppskrift: " + this.getOppskrift();
    }

    public String toSmallString() {
        return this.getNavn() + " (" + this.getPris() + " kr)";
    }
}
