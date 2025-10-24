package GFG_DSA_Beginner.TwoPointer;

import java.util.Arrays;

// Given an array arr[] and an integer target, determine if there exists a triplet in the array whose sum equals the given target.
// Return true if such a triplet exists, otherwise, return false.

public class hasTripletSum {
    public static boolean hasTripletSum(int[] arr, int target) {
        // code Here
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            int threeTarget = target - arr[i];

            int a = 0;
            int b = arr.length - 1;

            while (b != a) {
                int sum = arr[a] + arr[b];

                if (sum > threeTarget) {
                    --b;
                    continue;
                } else if (sum < threeTarget) {
                    ++a;
                    continue;
                }

                if (a != i && b != i) {
                    return true;
                }

                if (b == i) {
                    --b;
                } else {
                    ++a;
                }
            }
        }

        return false;
    }
}
