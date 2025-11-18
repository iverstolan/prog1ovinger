/** programmet skal gjøre om fra x antall sekunder til timer, minutter og sekunder
 *
 */

public class Oppgave3 {
    public static void main(String[] args) {
        int sekunder = 3943;
        int timer = sekunder / 3600;
        int minutter = sekunder % 3600 / 60;
        int restSekunder = sekunder % 60;


        System.out.println(sekunder + " sekunder omgjort til timer, minutter og sekunder er " + timer + " time(r), " + minutter + " minutte(r) og " + restSekunder + " sekunde(r) ");

    }
}
