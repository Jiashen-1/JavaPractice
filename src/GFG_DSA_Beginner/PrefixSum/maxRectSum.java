package GFG_DSA_Beginner.PrefixSum;

/*
Given a 2D matrix mat[][] with dimensions n×m. Find the maximum possible sum of any submatrix within the given matrix.
 */

import java.util.Arrays;

public class maxRectSum {
    public static void main(String[] args) {
        System.out.println(maxRectSum(new int[][]{
                {-1, -2},
                {-3, -4},
        }));
    }

    static int largestSum(int[] arr) {
        int max = Integer.MIN_VALUE;
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            max = Math.max(sum, max);

            if (sum < 0) {
                sum = 0;
            }
        }

        return max;
    }

    public static int maxRectSum(int[][] mat) {
        // code here
        int max = Integer.MIN_VALUE;
        int[] sum = new int[mat.length];

        for (int left = 0; left < mat[0].length; left++) {
            Arrays.fill(sum, 0);

            for (int right = left; right < mat[0].length; right++) {
                // adding onto the sum
                for (int i = 0; i < mat.length; i++) {
                    sum[i] += mat[i][right];
                }

                int largest = largestSum(sum);

                max = Math.max(largest, max);
            }
        }

        return max;
    }
}
