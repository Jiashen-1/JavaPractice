package USACOGuide.GreedyAlgorithms;

import java.io.*;
import java.util.*;

public class EvenMoreOddPhotos {

    public static void main(String[] args) throws IOException {
        //PrintWriter writer = new PrintWriter("outofplace.out");
        int n = p(r());
        StringTokenizer t = s(r());

        int oddCount = 0;
        int evenCount = 0;

        for (int i = 0; i < n; i++) {
            int num = p(t.nextToken());
            if (num % 2 == 0) {
                evenCount++;
            } else oddCount++;
        }

        int count = 0;
        // if even surplus just ignore it
        if (evenCount > oddCount) {
            evenCount = oddCount;
            System.out.println(evenCount + oddCount + 1);
            return;
        }

        // if odd amount of odd surplus, make a 3 pair
        if ((oddCount - evenCount) % 3 == 1) {
            oddCount -= 2;
        }

        count = evenCount * 2;
        int rest = oddCount - evenCount;
        if (rest > 0) {
            int trios = Math.floorDiv(rest, 3);
            count += trios * 2;
            int fin = rest - trios * 3;

            if (fin == 2) {
                count += 1;
            }
        }
        System.out.println(count);
    }

    static BufferedReader reader;

    static {
        try {
            reader = new BufferedReader(new InputStreamReader(System.in));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public EvenMoreOddPhotos() throws Exception {}

    public static String r() throws IOException { // quick read
        return reader.readLine();
    }

    public static int p(String n) { // quick parse
        return Integer.parseInt(n);
    }

    public static StringTokenizer s(String a) { // quick tokenize
        return new StringTokenizer(a);
    }
}