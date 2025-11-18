

public class Oppgave2 {
    public static void main(String[] args) {
        double kjottA = 35.90/450; /* Skriv inn prisen for kjøttdeigen og hvor mange gram det er */
        double kjottB = 39.50/500; /* Skriv inn prisen for kjøttdeigen og hvor mange gram det er */

        if (kjottA > kjottB) {
            System.out.println("Kjøttdeig B er billigst! Den har en kilospris på " + (kjottB*1000) + "kr");
        } else {
            System.out.println("Kjøttdeig A er billigst! Den har en kilospris på " + (kjottA*1000) + "kr");

        }
    }
}
