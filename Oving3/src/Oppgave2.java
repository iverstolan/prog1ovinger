import java.util.Scanner;

public class Oppgave2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Skriv inn tallet du vil undersøke om er et primtall:");

        int tall = sc.nextInt();

        if (tall < 2) {
            System.out.println("Du må undersøke et tall høyere enn 1!");
        }

        for (int i = 2; i <= tall; i++ ) {
            if (tall % i == 0 && i < tall) {
                System.out.println(tall + " er ikke et primtall!");
                break;
            } else if (tall % i == 0)
                System.out.println(tall + " er et primtall!");
        }
    }
}
