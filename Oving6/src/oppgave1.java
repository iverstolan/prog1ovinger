import java.util.Random;

public class oppgave1 {

    public static void main(String[] args) {

        Random random = new Random();

        int[] antall = new int[10];
        float[] stjerner = new float[10];

        for (int i = 0; i < 3000; i++) {
            int tall = random.nextInt(10);
            antall[tall]++;
            stjerner[tall] += (float) 1 / 100;
        }

        for (int i = 0; i < antall.length; i++) {
            int antallStjerner = Math.round(stjerner[i]);
            String stars = "*".repeat(antallStjerner);
            System.out.println(i + ": " + antall[i] + " " + stars);

        }
    }
}

