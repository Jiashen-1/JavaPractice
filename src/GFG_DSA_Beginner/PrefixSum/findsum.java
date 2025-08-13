package GFG_DSA_Beginner.PrefixSum;

/*
Given an array of integers, arr[]. Find if there is a subarray (of size at least one) with 0 sum. Return true/false
depending upon whether there is a subarray present with 0-sum or not.
 */

import java.util.HashSet;
import java.util.Set;

public class findsum {
    static boolean findsum(int arr[]) {
        Set<Integer> sums = new HashSet<>();
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sums.contains(sum) || arr[i] == 0 || sum == 0) {
                return true;
            } else {
                sums.add(sum);
            }
        }

        return false;
    }
}
