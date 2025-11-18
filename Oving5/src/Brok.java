public class Brok {

    int teller;
    int nevner;

    public Brok(int teller, int nevner) {
        this.teller = teller;
        if (nevner == 0) {
            throw new IllegalArgumentException("Nevner kan ikke være 0.");
        }
        this.nevner = nevner;
    }

    public Brok(int teller) {
        this.teller = teller;
        this.nevner = 1;
    }

    private int gcd(int a, int b) { // Euklids algoritme for å finne største felles divisor
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private void forkort() {
        int gcd = gcd(Math.abs(teller), Math.abs(nevner)); // bruk absoluttverdi i tilfelle negativ brøk. Største felles  er et positivt tall
        teller /= gcd;
        nevner /= gcd;
    }

    public int getTeller() {
        System.out.println(teller);
        return teller;
    }

    public int getNevner() {
        System.out.println(nevner);
        return nevner;
    }

    void adder(Brok b) {
        this.teller = (this.teller * b.nevner) + (this.nevner * b.teller);
        this.nevner = this.nevner * b.nevner;
        forkort();
    }

    void subtraher(Brok b) {
        this.teller = (this.teller * b.nevner) - (this.nevner * b.teller);
        this.nevner = this.nevner * b.nevner;
        forkort();
    }

    void multipliser(Brok b) {
        this.teller = this.teller * b.teller;
        this.nevner = this.nevner * b.nevner;
        forkort();
    }

    void divider(Brok b) {
        this.teller = this.teller * b.nevner;
        this.nevner = this.nevner * b.teller;
        forkort();
    }

    @Override // Gjør om utskriften min til en lesbar streng istedenfor klassenavn + hashkode i heksadesimal
    public String toString() {
        return teller + "/" + nevner;
    }

    public static void main(String[] args) { //Testklient

        // Brok feil = new Brok(5,0);
        Brok enhalv = new Brok(1,2);
        Brok tre = new Brok(3);

        enhalv.divider(tre);
        System.out.println(enhalv);

        enhalv.multipliser(tre);
        System.out.println(enhalv);

        enhalv.adder(tre);
        System.out.println(enhalv);

        enhalv.subtraher(tre);
        System.out.println(enhalv);

        enhalv.multipliser(tre);
        System.out.println(enhalv);

        enhalv.multipliser(enhalv);
        System.out.println(enhalv);

        enhalv.getTeller();
        enhalv.getNevner();


    }
}



