public class oppgave1 {

    public static void main(String[] args) {
        nyString a = nyString.fyllString("Jeg er 22 år");
        nyString b = nyString.forkortString("Norsk Teknologisk Naturvitenskapelig Universitet");
        nyString c = nyString.tegnFjerner("Hei mitt navn er Iver!", 'i');

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
