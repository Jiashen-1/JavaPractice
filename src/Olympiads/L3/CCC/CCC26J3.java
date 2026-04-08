package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC26J3 {
    public static void main(String[] args) throws Exception {
        String N = reader.readLine();
        String M = reader.readLine();

        HashMap<Character, Character> winner = new HashMap<>();
        winner.put('R', 'G');
        winner.put('G', 'B');
        winner.put('B', 'R');

        int nLength = N.length(), mLength = M.length();

        int p1 = 0;
        int p2 = 0;

        int nCount = 0;
        int mCount = 0;

        while (p1 < nLength && p2 < mLength) {
            if (N.charAt(p1) == M.charAt(p2)) {
                p1++; p2++; nCount++; mCount++;
            } else {
                char one = N.charAt(p1);
                char two = M.charAt(p2);
                if (winner.get(one) == two) {
                    p2++;
                    nCount++;
                } else {
                    p1++;
                    mCount++;
                }
            }
        }

        nCount += (nLength - p1);
        mCount += (mLength - p2);
        System.out.println(nCount);
        System.out.println(mCount);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}