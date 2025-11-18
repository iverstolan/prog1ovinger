import java.lang.*;

public final class nyString {

    private final String n;

    private nyString(String s) {
        n = s;
    }

    public static nyString fyllString(String s) {
        return new nyString(s);
    }

    public static nyString forkortString(String a) {
        String[] ord = a.trim().split(" ");
        StringBuilder sb = new StringBuilder();
        for (String ordDel : ord) {
            if (!ordDel.isEmpty()) {
                sb.append(ordDel.charAt(0));
            }
        }
        return new nyString(sb.toString());
    }

    public static nyString tegnFjerner(String a, char c) {
        char cLower = Character.toLowerCase(c);
        char cUpper = Character.toUpperCase(c);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            if (ch != cLower && ch != cUpper) {
                sb.append(ch);
            }
        }
        return new nyString(sb.toString());
    }

    @Override
    public String toString() {
        return n;
    }
}
