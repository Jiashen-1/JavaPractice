package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Chemistry {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());
        StringBuilder b = new StringBuilder();
        if (N == 1 & M == 1) {
            System.out.println(1);
            System.out.println(1);
            return;
        } else if (N == 1 || M == 1) {
            System.out.println(2);
        } else {
            System.out.println(4);
        }

        if (M != 1) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < M; j++) {
                    if (i % 2 == 0) {
                        if (j % 2 == 0) b.append(1).append(" ");
                        else b.append(2).append(" ");
                    } else {
                        if (j % 2 == 0) b.append(3).append(" ");
                        else b.append(4).append(" ");
                    }
                }
                System.out.println(b.toString().strip());
                b.delete(0, b.length() - 1);
            }
        }
        else {
            for (int i = 0; i < N; i++) {
                System.out.println(i % 2 == 0 ? 1 : 2);
            }
        }
    }
}
