package GFG_DSA_Beginner.SlidingWindow;

/*
Given an array a of length n and a number k, find the largest sum of the subarray containing at least k numbers.
It is guaranteed that the size of array is at-least k.

Sub-Topic : Kadane's Algorithm
 */

public class maxSumWithK {
    public static void main(String[] args) {
        System.out.println(maxSumWithK(new long[]{-5, -4}, 2, 2));
    }

    public static long maxSumWithK(long a[], long n, long k) {
        long sum = 0;
        long prev = 0;
        int end_prev = -1;
        long max;

        for (int i = 0; i < k; i++) {
            sum += a[i];
        }

        max = sum;

        for (int i = (int) k; i < ((int) n); i++) {
            sum += a[i];

            end_prev += 1;
            prev += a[end_prev];
            if (prev < 0 && (i - end_prev) >= k) {
                sum -= prev;
                prev = 0;
            }

            max = Math.max(max, sum);
        }

        return max;
    }
}
