import java.util.*;

public class ArrangementRegister {

    private static ArrayList<Arrangement> Arrangements;

    public ArrangementRegister() {
        Arrangements = new ArrayList<>();
    }

    public void newArrangement(String name,
                               String location,
                               String organizer,
                               String type,
                               long arrangementTime) {

        int id = Arrangements.size();

        Arrangements.add(new Arrangement(id, name, location, organizer, type, arrangementTime));
    }

    public ArrayList<Arrangement> listSameLocation(String location) {

        ArrayList<Arrangement> listSameLocation = new ArrayList<>();

        for (Arrangement arrangement : Arrangements) {
            if (arrangement.getLocation().equals(location)) {
                listSameLocation.add(arrangement);
            }
        }
        return listSameLocation;
    }

    public ArrayList<Arrangement> listSameDate(long date) {

        ArrayList<Arrangement> listSameDate = new ArrayList<>();

        for (Arrangement arrangement : Arrangements) {
            double arrangementDate = (int) Math.floor((double) arrangement.getArrangementTime() / 10000);
            if (arrangementDate == date) {
                listSameDate.add(arrangement);
            }

        }
        return listSameDate;
    }

    public ArrayList<Arrangement> betweenDate(long date1, long date2) {

        ArrayList<Arrangement> listBetweenDate = new ArrayList<>();

        for (Arrangement arrangement : Arrangements) {
            double arrangementDate = (int) Math.floor((double) arrangement.getArrangementTime() / 10000);
            if (arrangementDate >= date1 && arrangementDate <= date2) {
                listBetweenDate.add(arrangement);
            }

        }

        Comparator<Arrangement> sortByDate = (Arrangement a1, Arrangement a2) -> (int)a1.getArrangementTime() - (int)a2.getArrangementTime();
        listBetweenDate.sort(sortByDate);

        return listBetweenDate;
    }

    public String toString() {
        StringBuilder text = new StringBuilder();
        for (Arrangement arrangement : Arrangements) {
            text.append(arrangement.toString()).append("\n");
        }
        return text.toString();
    }

    public static void main(String[] args) {
        ArrangementRegister AR = new ArrangementRegister();
        AR.newArrangement("House party","House","Iver","Party",202512191800L);
        AR.newArrangement("Study session", "School", "Iver","Schoolwork",202512191130L);
        AR.newArrangement("Movie watching","House","Iver","Fun",202601021900L);

        ArrayList<Arrangement> sameDate = (AR.listSameDate(20251219));
        ArrayList<Arrangement> samePlace = AR.listSameLocation("House");
        ArrayList<Arrangement> betweenDate = AR.betweenDate(20250101, 20260101);

        for (Arrangement a : sameDate) {
            System.out.println(a);
        }

        System.out.println();

        for (Arrangement a : samePlace) {
            System.out.println(a);
        }

        System.out.println();

        for (Arrangement a : betweenDate) {
            System.out.println(a);
        }

        System.out.println();

        System.out.println(AR.toString());

    }
}


