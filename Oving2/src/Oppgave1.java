
import java.util.Scanner;

public class Oppgave1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Skriv inn året du vil undersøke om er et skuddår:");

        int age = sc.nextInt();

        if (age % 4 == 0 && age % 100 != 0) { // Sjekker om året er delbart med 4, men ikke med 100
            System.out.println(age + " er et skuddår!");
        } else if (age % 400 == 0) { // Sjekker om året er delbart med 400
            System.out.println(age + " er et skuddår!");
        } else {
            System.out.println(age + " er ikke et skuddår! ");

        }
    }
}