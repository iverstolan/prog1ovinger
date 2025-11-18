/** programmet skal regne om timer, minutter og sekunder til sammenlagt antall sekunder
 *
 */

public class Oppgave2 {
    public static void main(String[] args) {
        int timer = 2;
        int minutter = 6;
        int sekunder = 43;

        int sumSekunder = timer * 3600 + minutter * 60 + sekunder;

        System.out.println("Summen av " + timer + " timer, " + minutter + " minutter og " + sekunder + " sekunder er " + sumSekunder + " sekunder.");
    }
}
