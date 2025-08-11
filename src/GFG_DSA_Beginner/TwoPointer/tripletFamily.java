package GFG_DSA_Beginner.TwoPointer;

//Given an array arr of integers. First sort the array then find whether three numbers are such that the sum of two elements equals the third element.

import java.util.Arrays;

public class tripletFamily {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 5, 10};
        System.out.println(findTriplet(arr));
    }

    public static boolean findTriplet(int[] arr) {
        Arrays.sort(arr);
        for (int i = 1; i < arr.length; i++) {
            int target = arr[i];
            int a = 0;
            int b = i - 1;

            while (a != b) {
                int sum = arr[a] + arr[b];

                if (sum > target) {
                    --b;
                    continue;
                } else if (sum < target) {
                    ++a;
                    continue;
                }

                return true;
            }
        }

        return false;
    }
}
