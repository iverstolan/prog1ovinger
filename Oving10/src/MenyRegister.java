
import java.util.*;


public class MenyRegister {

    public ArrayList<Meny> menyer;
    public ArrayList<Rett> retter;

    public MenyRegister() {
        menyer = new ArrayList<>();
        retter = new ArrayList<>();
    }

    public Rett nyRett (String navn, String type, Double pris, String oppskrift) {
        Rett nyRett = new Rett(navn, type, pris, oppskrift);
        retter.add(nyRett);
        return nyRett;
    }

    public ArrayList<Rett> finnRett (String navn) {

        ArrayList<Rett> navnArr = new ArrayList<>();
        for (Rett rett : retter) {
            if (rett.getNavn().equalsIgnoreCase(navn)) {
                navnArr.add(rett);
            }

        } return navnArr;
    }

    public ArrayList<Rett> finnRetterAvType (String type) {
        ArrayList<Rett> retterArr = new ArrayList<>();
        for (Rett rett : retter) {
            if (rett.getType().equalsIgnoreCase(type)) {
                retterArr.add(rett);
            }
        } return retterArr;
    }

    public Meny nyMeny (ArrayList<Rett> menyRetter) {
        Meny nyMeny = new Meny(menyRetter);
        menyer.add(nyMeny);
        return nyMeny;
    }

    public ArrayList<Meny> finnMenyerMedPris (double pris1, double pris2) {
        ArrayList<Meny> menyerInnenforPris = new ArrayList<>();
        for (Meny meny : menyer) {
            if (meny.getPris() >= pris1 && meny.getPris() <= pris2) {
                menyerInnenforPris.add(meny);
            }
        } return menyerInnenforPris;
    }


}
