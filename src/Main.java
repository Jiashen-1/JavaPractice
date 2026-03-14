
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        get();
        int N = g(), X = g();
        if (N % 2 == 1) {
            if (X % 2 == 1) {
                System.out.println(N / 2);
            } else {
                System.out.println(N / 2 + 1);
            }
        } else {
            System.out.println(N / 2);
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}