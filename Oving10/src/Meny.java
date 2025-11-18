import java.util.*;

public class Meny {

    private ArrayList<Rett> menyRetter;

    public Meny(ArrayList<Rett> menyRetter) {
        this.menyRetter = menyRetter;
    }

    public ArrayList<Rett> getMenyRetter() {
        return menyRetter;
    }


    public double getPris() {
        double sum = 0;
        for (Rett rett : menyRetter) {
            sum += rett.getPris();
        }
        return sum;
    }

    public String toString() {
        String menyRetter = "";
        for (int i = 0; i < getMenyRetter().size(); i++) {
            if (i != 0) {
                menyRetter = menyRetter + ", ";
            }
            menyRetter = menyRetter + getMenyRetter().get(i).toSmallString();
        }
        menyRetter = menyRetter + "\nTotalPris: " + getPris();
        return menyRetter;

    }

}
