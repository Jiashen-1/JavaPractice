package Olympiads.L3.USACO;

import java.io.*;
import java.util.*;

public class AngryCowsSilver {

    public static void main(String[] args) throws Exception {
        PrintWriter p = new PrintWriter("angry.out");
        get();
        int N = g(), K = g();
        int[] bales = new int[N];
        for (int i = 0; i < N; i++) {
            bales[i] = Integer.parseInt(reader.readLine());
        }
        bales = Arrays.stream(bales).sorted().toArray();
        int left = 0;
        int right = (int) 1e9;

        while (left < right) {
            int mid = (left + right) / 2;
            int baleCurr = 0;
            int prevCowPos;
            //f
            for(int i = 0; i < K; i++) {
                if (baleCurr < N) {
                    prevCowPos = bales[baleCurr] + mid;
                    while (baleCurr != N && bales[baleCurr] >= prevCowPos - mid && bales[baleCurr] <= prevCowPos + mid) {
                        baleCurr++;
                    }
                } else break;
            }

            if (baleCurr == N) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        p.println(left);
        p.close();
    }

    static BufferedReader reader;

    static {
        try {
            reader = new BufferedReader(new FileReader("angry.in"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
