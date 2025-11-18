
import java.util.Scanner;

public class Oppgave1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Skriv inn fra hvilken gangetabell du vil se:");

        int startTall = sc.nextInt();

        System.out.println("Skriv inn hvilken gangetabell du vil se til");

        int endTall = sc.nextInt();

        if (endTall < startTall) {
            System.out.println("Sluttallet må være høyere enn starttallet");
            System.exit(0);
        }

        for (int i = startTall; i <= endTall; i++) {

            for (int g = 1; g < 11; g++) {
                System.out.println(i + "x" + g + "=" + i * g);
            }
        }
    }
}






