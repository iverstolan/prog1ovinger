import java.util.*;

public class Oppgaveoversikt {

    private static ArrayList<Student> studenter;

    private int antStud = 0;

    public Oppgaveoversikt() {
        studenter = new ArrayList<Student>();
    }

    public int getAntStud() {
        return studenter.size();
    }

    public int getAntOppgStud(Student student) {
        int antall = student.getAntOppg();
        return antall;
    }

    public void nyStudent(String navn, int antOppg) {
        boolean uniktNavn = true;
        for (int i = 0; i < getAntStud(); i++) {
            if (studenter.get(i).getNavn().equals(navn)) {
                uniktNavn = false;
            }
        }
        if (uniktNavn) {
            studenter.add(new Student(navn, antOppg));
        }
        else {
            System.out.println("Dette navnet er allerede i bruk!");
        }
    }

    public void økAntOppg(Student student, int okning) {
        student.økAntOppg(okning);
    }

    public int studentId(String navn) {
        int index = 0;
        for (int i = 0; i < studenter.size(); i++) {
            if (studenter.get(i).getNavn().equals(navn)) {
                index = i;
            }
        }
        return index;
    }
    public String toString() {
        String tekst = "";
        for (int i = 0; i < getAntStud(); i++) {
            tekst = tekst + studenter.get(i).toString() + " | ";
        }
        return tekst;
    }

    public static void main(String[] args) {
        Oppgaveoversikt op = new Oppgaveoversikt();
        op.nyStudent("Iver", 0);
        op.nyStudent("Knut", 1);
        op.nyStudent("Geir", 0);

        System.out.println("Det er totalt " + op.getAntStud() + " studenter");

        int id = op.studentId("Geir");
        Student Geir = studenter.get(id);
        op.økAntOppg(Geir, 2);

        System.out.println("Geir har løst " + op.getAntOppgStud(Geir) + " oppgaver.");

        System.out.println(op.toString());


    }
}

