package GFG_DSA_Beginner.PrefixSum;

/*
Given two binary arrays, a1[] and a2[] of equal length. Find the length of longest common span (i, j), where i<= j
such that a1[i] + a1[i+1] + .... + a1[j] =  a2[i] + a2[i+1] + ... + a2[j].
 */

import java.util.HashMap;
import java.util.Map;

public class equalSumSpan {
    public static void main(String[] args) {
        System.out.println(equalSumSpan(new int[]{0, 1, 0, 0, 0, 0}, new int[]{1, 0, 1, 0, 0, 1}));
    }

    public static int equalSumSpan(int[] a1, int[] a2) {
        // code here
        int max = 0;
        Map<Integer, Integer> diffs = new HashMap<>();

        diffs.put(0, -1);

        int sum1 = 0;
        int sum2 = 0;

        for (int k = 0; k < a1.length; k++) {
            sum1 += a1[k];
            sum2 += a2[k];

            int diff = sum2 - sum1;

            if (diffs.containsKey(diff)) {
                //get range
                max = Math.max(max, k - diffs.get(diff));
            } else {
                diffs.put(diff, k);
            }
        }

        return max;
    }
}
