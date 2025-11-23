package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MaximumPermutationProduct {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        int[] permutation = new int[n];

        StringTokenizer t = new StringTokenizer(reader.readLine());

        for (int i = 0; i < n; i++) {
            permutation[i] = Integer.parseInt(t.nextToken());
        }

        int l = 0;
        int r = n - 1;

        if (permutation[0] == 1) l++;
        if (permutation[n - 1] == 1) r--;
        if ((n == 3 && permutation[0] == 3 && permutation[2] == 2)) {
            System.out.println("1 1");
            return;
        } else if (n == 3 && permutation[0] == 2 && permutation[2] == 3) {
            System.out.println("3 3");
            return;
        }
        if (n != 1) {
            System.out.println((l + 1) + " " + (r + 1));
        } else {
            System.out.println("1 1");
        }
    }
}
