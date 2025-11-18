/** programmet skal regne om et oppgitt antall tommer til cm
 *
 */


public class Oppgave1 {
    public static void main(String[] args) {
        double tommer = 9.55; /* input for antall tommer som skal omgjøres til cm */
        double konverteringsForhold = 2.54; /* forholdet mellom en tomme og cm */
        System.out.println(tommer + " tommer tilsvarer: " + tommer * konverteringsForhold + "cm");
    }
}