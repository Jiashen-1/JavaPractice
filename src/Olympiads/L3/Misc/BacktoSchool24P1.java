package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class BacktoSchool24P1 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(t.nextToken());
        int m = Integer.parseInt(t.nextToken());
        int k = Integer.parseInt(t.nextToken());

        int[][] nma = new int[n][m];
        int[][] nmb = new int[n][m];

        for (int i = 0; i < n; i++) {
            String a = reader.readLine();
            nma[i][0] = a.charAt(0) == 'B' ? 1 : 0;
            nmb[i][m - 1] = a.charAt(0) == 'A' ? 1 : 0;
            for (int j = 1; j < m; j++) {
                if (a.charAt(j) == 'B') {
                    nma[i][j] = nma[i][j - 1] + 1;
                } else {
                    nma[i][j] = nma[i][j - 1];
                }
            }
            for (int j = m - 2; j >= 0; j--) {
                if (a.charAt(j) == 'A') {
                    nmb[i][j] = nmb[i][j + 1] + 1;
                } else {
                    nmb[i][j] = nmb[i][j + 1];
                }
            }

            for (int j = 0; j < m; j++) {
                boolean yes = true;
                boolean p = false;

                if (a.charAt(j) == 'A') {
                    int diff = nma[i][Math.min(j + k, m - 1)] - nma[i][j];
                    if (diff >= 1) {
                        yes = false;
                    }
                } else if (a.charAt(j) == 'B') {
                    int diff = nmb[i][Math.max(j - k, 0)] - nmb[i][j];
                    if (diff >= 1) {
                        yes = false;
                    }
                } else p = true;

                if (p) {
                    System.out.print(".");
                } else if (yes) {
                    System.out.print("Y");
                } else {
                    System.out.print("N");
                }

                if (j == m - 1) {
                    System.out.print("\n");
                }
            }
        }
    }
}
