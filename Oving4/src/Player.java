public class Player {
    String navn;
    int sumPoeng;

    public Player(String navn, int sumPoeng) {
        this.navn = navn;
        this.sumPoeng = sumPoeng;
    }

    public int getSumPoeng() {
        return sumPoeng;
    }

    java.util.Random terning = new java.util.Random();

    public int kastTerningen() {
        return terning.nextInt(1,7);
    }

    public boolean erFerdig() {
        return sumPoeng == 100;
    }

    public static void main(String[] args) {
        Player kari = new Player("Kari", 0);
        Player knut = new Player("Knut", 0);

        int runde = 0;

        while (!kari.erFerdig() && !knut.erFerdig()) {
            runde++;
            System.out.println("Rundenummer: " + runde);

            int kariKast = kari.kastTerningen();
            int knutKast = knut.kastTerningen();

            if (kari.sumPoeng > 100) {
                kari.sumPoeng -= kariKast;
            } else kari.sumPoeng += kariKast;
            if (knut.sumPoeng > 100) {
                knut.sumPoeng -= knutKast;
            } else knut.sumPoeng += knutKast;

            if (kariKast == 1) {kari.sumPoeng = 0;}
            if (knutKast == 1) {knut.sumPoeng = 0;}

            if (kari.sumPoeng > 100) {
                System.out.println("Kari har fått over 100 og må derfor trekke sitt neste kast fra summmen og prøve å få nøyaktig 100! Hun får " +  kariKast + " og summen hennes nå er " + kari.getSumPoeng());
            } else System.out.println("Kari kaster terningen og får " + kariKast + ", summen hennes nå er " + kari.getSumPoeng());
            if (knut.sumPoeng > 100) {
                System.out.println("Knut har fått over 100 og må derfor trekke sitt neste kast fra summen og prøve å få nøyaktig 100! Han får " +  knutKast + " og summen hans nå er " + knut.getSumPoeng());
            } else System.out.println("Knut kaster terningen og får " + knutKast + ", summen hans nå er " + knut.getSumPoeng());

            if (kari.erFerdig()) {System.out.println("Kari har vunnet!");}
            if (knut.erFerdig()) {System.out.println("Knut har vunnet!");}

        }

        }
    }


