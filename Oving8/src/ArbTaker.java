import java.util.*;

public class ArbTaker {

    Person personalia;
    int arbtakernr;
    int ansettelsesAar;
    double maanedsLoenn;
    double skatteProsent;

    public ArbTaker(Person personalia,
                    int arbtakernr,
                    int ansettelsesAar,
                    double maanedsLoenn,
                    double skatteProsent) {

        this.personalia = personalia;
        this.arbtakernr = arbtakernr;
        this.ansettelsesAar = ansettelsesAar;
        this.maanedsLoenn = maanedsLoenn;
        this.skatteProsent = skatteProsent;

    }

    public Double getMaanedsLoenn() {
        return this.maanedsLoenn;
    }
    public Double getSkatteProsent() {
        return this.skatteProsent;
    }
    public String getPersonalia() {
        return (personalia.getFornavn() + ", " + personalia.getEtternavn() + ", " + personalia.getFodselsAar());
    }
    public int getArbtakernr() {
        return this.arbtakernr;
    }
    public int getAnsettelsesAar() {
        return this.ansettelsesAar;
    }

    public void setAnsettelsesAar(int ansettelsesAar) {
        this.ansettelsesAar = ansettelsesAar;
    }
    public void setMaanedsLoenn(Double maanedsLoenn) {
        this.maanedsLoenn = maanedsLoenn;
    }
    public void setSkatteProsent(Double skatteProsent) {
        this.skatteProsent = skatteProsent;
    }

    public double maanedsTrekk() {
        return maanedsLoenn * (skatteProsent/100);
    }

    public double bruttoLoenn() {
        return maanedsLoenn * 12;
    }

    public double aarligSkatt() {
        return maanedsLoenn * 10.5 * (skatteProsent/100);
    }

    public String printNavn() {
        return (personalia.getEtternavn() + ", " + personalia.getFornavn());
    }

    java.util.GregorianCalendar kalender = new java.util.GregorianCalendar();
    int aar = kalender.get(java.util.Calendar.YEAR);

    public int getAlder() {
        return aar - personalia.getFodselsAar();
    }

    public int ansiennitet () {
        return aar - ansettelsesAar;
    }

    public boolean ansiennitetSjekk(int aarSjekk) {
        if (ansiennitet() >= aarSjekk) {
            return true;
        } else  {
            return false;
        }
    }

    public String allInfo() {
       System.out.println("Personalia: " + getPersonalia());
       System.out.println("Arbeidstakernr: " + getArbtakernr());
       System.out.println("Ansettelsesår: " +getAnsettelsesAar());
       System.out.println("Månedslønn: " + getMaanedsLoenn());
       System.out.println("Skatteprosent: " + getSkatteProsent());
       System.out.println("Ansiennitet: " + ansiennitet());
        return "";
    }




}
