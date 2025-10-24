package GFG_DSA_Beginner.PrefixSum;

/*
Given an array, arr[] construct a product array, res[] where each element in res[i] is the product of all elements
in arr[] except arr[i]. Return this resultant array, res[].
Note: Each element is res[] lies inside the 32-bit integer range.
 */

import java.util.Arrays;

public class productExceptSelf {
    public static int[] productExceptSelf(int[] arr) {
        // code here
        int[] res = new int[arr.length];
        long product = 1;
        int zeros = 0;

        for(int a : arr) {
            if (a == 0) {
                zeros++;
            } else {
                product *= a;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (zeros == 0) {
                res[i] = (int) (product / (long) arr[i]);
            } else if (arr[i] != 0 && zeros == 1) {
                res[i] = 0;
            } else if (arr[i] == 0 & zeros == 1) {
                res[i] = (int) product;
            } else if (zeros == 2) {
                break;
            }
        }

        return res;
    }
}
