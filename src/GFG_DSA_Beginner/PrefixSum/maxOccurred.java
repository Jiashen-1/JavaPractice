package GFG_DSA_Beginner.PrefixSum;

/*
You are given two integer arrays L[] and R[], where each L[i] and R[i] define the start and end of a range
respectively. The goal is to find the integer that appears in the most number of these ranges. If multiple integers
occur in the same maximum number of ranges, then return the smallest integer among them.
 */

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class maxOccurred {
    public static int maxOccurred(List<Integer> L, List<Integer> R) {
        int m = R.stream().max(Comparator.naturalOrder()).orElse(0);
        int[] frequencies = new int[m + 2];

        for (int i = 0; i < L.size(); i++) {
            frequencies[L.get(i)]++;
            frequencies[R.get(i) + 1]--;
        }

        int max = 0;
        int index = 0;

        for (int i = 1; i <= m; i++) {
            frequencies[i] = frequencies[i - 1] + frequencies[i];

            if (frequencies[i] > max) {
                max = frequencies[i];
                index = i;
            }
        }

        return index;
    }
}
