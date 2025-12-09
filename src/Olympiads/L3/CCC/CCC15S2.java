package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC15S2 {
    static int get(char c) {
        if (c == 'S') {
            return 1;
        } else if (c == 'M') {
            return 2;
        } else return 3;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int J = Integer.parseInt(reader.readLine());
        int A = Integer.parseInt(reader.readLine());
        int[] jerseys = new int[J + 1];
        boolean[] take = new boolean[J + 1];
        for (int i = 1; i <= J; i++) {
            char c = reader.readLine().charAt(0);
            jerseys[i] = get(c);
        }
        int count = 0;

        for (int i = 0; i < A; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int a = get(t.nextToken().charAt(0));
            int b = Integer.parseInt(t.nextToken());

            if (!take[b]) {
                if (jerseys[b] >= a) {
                    count++;
                    take[b] = true;
                }
            }
        }

        System.out.println(count);
    }
}
