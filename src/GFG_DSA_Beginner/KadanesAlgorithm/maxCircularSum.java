package GFG_DSA_Beginner.KadanesAlgorithm;

/*
You are given a circular array arr[] of integers, find the maximum possible sum of a non-empty subarray. In a
circular array, the subarray can start at the end and wrap around to the beginning. Return the maximum non-empty
subarray sum, considering both non-wrapping and wrapping cases.
 */

import java.util.Arrays;

public class maxCircularSum {
    public static void main(String[] args) {
        System.out.println(
                maxCircularSum(
                        new int[]{5, -2, 3, 4}
                )
        );
    }

    public static int maxCircularSum(int arr[]) {
        // code here
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int minValue = Integer.MAX_VALUE;
        int sum = 0;
        int total = Arrays.stream(arr).sum();

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            max = Math.max(sum, max);

            if (sum < 0) {
                sum = 0;
            }
        }

        sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            min = Math.min(sum, min);
            minValue = Math.min(minValue, arr[i]);

            if (sum > 0) sum = 0;
        }

        return Math.max(max, (total == min ? minValue : total - min));
    }
}
