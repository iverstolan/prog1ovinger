import java.util.Random;

public class MinRandom {
    Random random = new Random();

    public int nesteHeltall(int nedre, int ovre) {
        if (nedre > ovre) {
            throw new IllegalArgumentException("Øvre må være større enn nedre");
        }
        return random.nextInt(ovre - nedre + 1) + nedre; //nextInt fungerer i intervallet [0, argument).
    }

    public double nesteDesimaltall(double nedre, double ovre) {
        if (nedre > ovre) {
            throw new IllegalArgumentException("Øvre må være større enn nedre");
        }
        return random.nextDouble() * (ovre - nedre) + nedre; //nextDouble genererer et desimaltall i intervallet [0, 1).
    }
    public static void main(String[] args) {
        MinRandom mr = new MinRandom();

        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));
        System.out.println(mr.nesteHeltall(0,10));

        System.out.println(mr.nesteDesimaltall(8,10));
        System.out.println(mr.nesteDesimaltall(8,10));
        System.out.println(mr.nesteDesimaltall(8,10));
        System.out.println(mr.nesteDesimaltall(8,10));
        System.out.println(mr.nesteDesimaltall(8,10));
        System.out.println(mr.nesteDesimaltall(8,10));
        System.out.println(mr.nesteDesimaltall(8,10));
        System.out.println(mr.nesteDesimaltall(8,10));











    }
}





