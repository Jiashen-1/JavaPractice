package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC24S2 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t1 = new StringTokenizer(reader.readLine());
        int t = Integer.parseInt(t1.nextToken());
        int n = Integer.parseInt(t1.nextToken());

        for (int i = 0; i < t; i++) {
            boolean nextHeavy = false;
            String curr = reader.readLine();
            boolean bad = false;
            int[] letters = new int[26];

            for (int j = 0; j < n; j++) {
                letters[curr.charAt(j) - 'a']++;
            }
            if (letters[curr.charAt(0) - 'a'] == 1) {
                nextHeavy = true;
            }

            for (int j = 1; j < n; j++) {
                boolean heavy = letters[curr.charAt(j) - 'a'] > 1;
                if ((nextHeavy && !heavy) || (!nextHeavy && heavy)) {
                    bad = true;
                    break;
                }
                nextHeavy = !nextHeavy;
            }

            System.out.println(bad ? "F" : "T");
        }
    }
}
