public class Oppgave3 {
    public static void main(String[] args) {

        Matrise a = Matrise.fyllMatrise(new double [][] {{1.0,2.0},
                                                        {3.0,4.0}});
        Matrise b = Matrise.fyllMatrise(new double [][] {{1.0,1.0},
                                                        {2.0,3.0}});
        Matrise c = Matrise.fyllMatrise(new double [][] {{1.0,1.0,2.0},
                                                        {2.0,2.0,1.0}});

        Matrise d = Matrise.matriseAddisjon(a,b);

        Matrise e = Matrise.matriseMultiplikasjon(a,b);

        Matrise f = Matrise.matriseMultiplikasjon(a,c);

        Matrise g = Matrise.matriseTransponering(c);

        d.skrivUt();
        System.out.println();
        e.skrivUt();
        System.out.println();
        f.skrivUt();
        System.out.println();
        g.skrivUt();

    }


}
