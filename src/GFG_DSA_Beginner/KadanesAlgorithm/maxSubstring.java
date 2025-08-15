package GFG_DSA_Beginner.KadanesAlgorithm;

/*
Given a binary string S consisting of 0s and 1s. The task is to find the maximum difference of the number of 0s and
the number of 1s (number of 0s – number of 1s) in the substrings of a string.
 */

public class maxSubstring {
    public static void main(String[] args) {
        System.out.println(maxSubstring("111111"));
    }

    static int maxSubstring(String S) {
        // code here

        int max = Integer.MIN_VALUE;
        int diff = 0;

        for (int i = 0; i < S.length(); i++) {
            int number = Integer.parseInt(String.valueOf(S.charAt(i)));

            diff += (number == 0 ? 1 : -1);

            max = Math.max(diff, max);

            if (diff < 0) diff = 0;
        }

        return max;
    }
}
