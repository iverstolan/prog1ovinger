public class tekstBehandling {

    public tekstBehandling(String s) {}

    public static int antallOrd(String s) {
        int antall = 0;
        String [] ord = s.trim().split(" ");
        for (int i = 0; i < ord.length; i++) {
            antall ++;
        }
        return antall;
    }

    public static double snittLengde(String s) {
        int antallOrd = antallOrd(s);
        int sumBokstaver = 0;
        String [] ord = s.trim().split(" ");
        for (int i = 0; i < ord.length; i++) {
            int bokstaver = ord[i].length();
            sumBokstaver += bokstaver;
        }

        return (double) sumBokstaver / antallOrd;
    }

    public static double snittOrdPerPeriode(String s) {
        int antallOrd = 0;
        int antallPerioder = 0;

        String [] perioder = s.trim().split("[.!:?]+");
            for (int i = 0; i < perioder.length; i++) {
                antallPerioder ++;
                String [] periode = perioder[i].trim().split(" ");
                int ordPeriode = periode.length;
                antallOrd += ordPeriode;
            }

        return (double) antallOrd / antallPerioder;
    }

    public static String ordUtveskler(String s, String ord1, String ord2) {

        return s.replaceAll(ord1, ord2);
    }

    public static String upperCase(String s) {

        return s.toUpperCase();
    }

    public static String skrivUt(String s) {
        return s;
    }
}
