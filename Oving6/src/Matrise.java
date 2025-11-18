public final class Matrise {

    private final double[][] m;

    private Matrise(double[][] n) {
        m = n;
    }

    public static Matrise fyllMatrise (double[][] n) {
        return new Matrise(n);
    }

    public int getRader() {
        int rader = m.length;
        return rader;
    }

    public int getKolonner() {
        int kolonner = m[0].length;
        return kolonner;
    }

    public static Matrise matriseAddisjon(Matrise a, Matrise b) {
        if (a.getKolonner() != b.getKolonner() || a.getRader() != b.getRader()) {
            return null;
        }
        int rader = a.getRader();
        int kolonner = a.getKolonner();
        double[][] n = new double[rader][kolonner];
        for (int i = 0; i < rader; i++) {
            for (int j = 0; j < kolonner; j++) {
                n[i][j] = a.m[i][j] + b.m[i][j];
            }
        }
        return new Matrise(n);
    }

    public static Matrise matriseMultiplikasjon(Matrise a, Matrise b) {
        if (a.getKolonner() != b.getRader()) {
            return null;
        }
        int aRader = a.getRader();
        int aKolonner = a.getKolonner();
        int bKolonner = b.getKolonner();
        double[][] n = new double[aRader][bKolonner];
        for (int i = 0; i < aRader; i++) {
            for (int j = 0; j < bKolonner; j++) {
                for (int k = 0; k < aKolonner; k++) {
                    n[i][j] += a.m[i][k] * b.m[k][j];
                }
            }
        }
        return new Matrise(n);
    }

    public static Matrise matriseTransponering (Matrise a) {
        int rader = a.getRader();
        int kolonner = a.getKolonner();
        double[][] n = new double[kolonner][rader];
        for  (int i = 0; i < rader; i++) {
            for (int j = 0; j < kolonner; j++) {
                n[j][i] = a.m[i][j];
            }
        }
        return new Matrise(n);
    }

    public void skrivUt() {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
}



