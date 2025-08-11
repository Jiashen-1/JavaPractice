package GFG_DSA_Beginner.SlidingWindow;

/*
You are given an array of positive integers arr[] and an integer k.
In one operation, you can remove either the leftmost or the rightmost element from the array.
After each operation, the size of arr[] will be reduced by one.
Your have to determine the minimum number of operations required to make the total sum of removed elements exactly
equal to k. If it is not possible to achieve this, return -1.
 */

import java.util.Arrays;

public class minRemovals {
    public static void main(String[] args) {
        System.out.println(minRemovals(new int[]{3, 4, 1, 3, 2}, 5));
    }

    public static int minRemovals(int[] arr, int k) {
        // code here
        int kPrime = Arrays.stream(arr).sum() - k;
        int left = -1;
        int sum = 0;
        int largest = -1;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            while (sum > kPrime) {
                left++;
                sum -= arr[left];
            }

            if (sum == kPrime) {
                largest = Math.max(i - left, largest);
            }
        }

        return largest == -1 ? -1 : arr.length - largest;
    }
}
