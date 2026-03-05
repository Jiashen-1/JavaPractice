package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class CCC00S4 {
    public static void main(String[] args) throws Exception {
        int d = Integer.parseInt(reader.readLine());
        int c = Integer.parseInt(reader.readLine());
        int[] distances = new int[5281];
        Arrays.fill(distances, Integer.MAX_VALUE - 101);
        distances[0] = 0;
        int[] clubs = new int[c];
        for (int i = 0; i < c; i++) {
            int b = Integer.parseInt(reader.readLine());
            clubs[i] = b;
        }

        for (int i = 0; i <= 5280; i++) {
            for (int club : clubs) {
                if (i - club >= 0) {
                    distances[i] = Math.min(distances[i], distances[i - club] + 1);
                }
            }
        }

        if (distances[d] == Integer.MAX_VALUE - 101) {
            System.out.println("Roberta acknowledges defeat.");
        } else System.out.println("Roberta wins in " + distances[d] + " strokes.");
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}
