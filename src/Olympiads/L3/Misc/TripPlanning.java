package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class TripPlanning {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(t.nextToken());
        int m = Integer.parseInt(t.nextToken());
        String[] s = new String[n];

        for (int i = 0; i < n; i++) {
            s[i] = reader.readLine();
        }

        int back = 0;
        int max = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (s[j].charAt(i) == 'x') {
                    back = i + 1;
                    break;
                }
            }

            max = Math.max(max, i - back + 1);
        }

        System.out.println(max);
    }
}
