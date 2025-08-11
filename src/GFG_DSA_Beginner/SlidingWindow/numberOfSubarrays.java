package GFG_DSA_Beginner.SlidingWindow;

/*
Given a binary array arr[] and an integer target, return the number of non-empty subarrays with a sum equal to the target.
 */

public class numberOfSubarrays {
    public static void main(String[] args) {
        System.out.println(numberOfSubarrays(new int[]{1, 1, 1, 1, 1}, 5));
    }

    public static int numSmallerThan(int[] arr, int target) {
        int left = -1;
        int sum = 0;
        int num = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            while (sum > target) {
                left++;
                sum -= arr[left];
            }

            num += i - left;
        }

        return num;
    }

    public static int numberOfSubarrays(int[] arr, int target) {
        // code here
        return numSmallerThan(arr, target) - numSmallerThan(arr, target - 1);
    }
}
