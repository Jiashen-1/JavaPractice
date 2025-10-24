package GFG_DSA_Beginner.PrefixSum;

/*
Given an array of integers arr[], the task is to find the first equilibrium point in the array.

The equilibrium point in an array is an index (0-based indexing) such that the sum of all elements before that index is
the same as the sum of elements after it. Return -1 if no such point exists.
 */

import java.util.Arrays;

public class findEquilibrium {
    public static int findEquilibrium(int[] arr) {
        // code here
        int sum = Arrays.stream(arr).sum();
        int prefixsum = 0;

        for(int i = 0; i < arr.length; i++) {
            sum -= arr[i];

            if (prefixsum == sum - prefixsum) {
                return i;
            }

            sum += arr[i];
            prefixsum += arr[i];
        }

        return -1;
    }
}
