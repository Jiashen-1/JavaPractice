package GFG_DSA_Beginner.PrefixSum;

/*
Given an array of integers arr, return true if it is possible to split it in two subarrays (without reordering the
elements), such that the sum of the two subarrays are equal. If it is not possible then return false.
 */

import java.util.Arrays;

public class canSplit {
    public boolean canSplit(int[] arr) {
        // code here
        int sum = Arrays.stream(arr).sum();
        int presum = 0;

        for(int a: arr) {
            if (sum - presum == presum) {
                return true;
            }
            presum += a;
        }

        return false;
    }
}
