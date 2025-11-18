public class oppgave2 {
    public static void  main(String[] args) {
        String a = "a aa aøå aa æ";

        String b = "Jeg er 22 år gammel! Jeg heter Iver. Hva heter du da? Test kolon. A.";

        System.out.println(tekstBehandling.antallOrd(a));
        System.out.println(tekstBehandling.snittLengde(a));
        System.out.println(tekstBehandling.upperCase(b));
        System.out.println(tekstBehandling.snittOrdPerPeriode(b));
        System.out.println(tekstBehandling.skrivUt(b));
        System.out.println(tekstBehandling.ordUtveskler(b,"Jeg","Du"));
    }
}
