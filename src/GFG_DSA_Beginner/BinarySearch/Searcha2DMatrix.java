package GFG_DSA_Beginner.BinarySearch;

/*
You are given an m x n integer matrix with the following two properties:

Each row is sorted in non-decreasing order.
The first integer of each row is greater than the last integer of the previous row.
Given an integer target, return true if target is in matrix or false otherwise.

You must write a solution in O(log(m * n)) time complexity.
 */

public class Searcha2DMatrix {
    public int getValue(int[][] matrix, int longness) {
        return matrix[longness / matrix[0].length][longness % matrix[0].length];
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        int left = 0;
        int right = matrix.length * matrix[0].length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midVal = getValue(matrix, mid);

            if (midVal == target) {
                return true;
            } else if (midVal < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }
}
