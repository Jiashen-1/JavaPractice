package GFG_DSA_Beginner.SlidingWindow;

/*
Given an array of positive numbers, the task is to find the number of possible contiguous
subarrays having product less than a given number k.
 */

public class countSubArrayProductLessThanK {
    public static void main(String[] args) {
        System.out.println(countSubArrayProductLessThanK(new long[]{1, 2, 3, 4}, 4, 10));
    }

    public static long countSubArrayProductLessThanK(long arr[], int n, long k) {
        int left = -1;
        long count = 0;
        long product = 1;

        for (int i = 0; i < n; i++) {
            product *= arr[i];

            while (product >= k && left < i) {
                left++;
                product /= arr[left];
            }

            count += i - left;
        }

        return count;
    }
}
