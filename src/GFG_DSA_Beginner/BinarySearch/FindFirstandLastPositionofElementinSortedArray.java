package GFG_DSA_Beginner.BinarySearch;

/*
Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given
target value.

If target is not found in the array, return [-1, -1].

You must write an algorithm with O(log n) runtime complexity.
 */

import java.util.Arrays;

public class FindFirstandLastPositionofElementinSortedArray {
    public int[] searchRange(int[] nums, int target) {
        int[] bounds = new int[2];
        Arrays.fill(bounds, -1);

        int start = -1;
        int end = -1;

        {
            int left = 0;
            int right = nums.length - 1;
            int mid = -1;

            while(left <= right) {
                mid = (left + right) / 2;
                int midVal = nums[mid];

                if (midVal < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            start = mid;
        }

        {
            int left = 0;
            int right = nums.length - 1;
            int mid = -1;

            while(left <= right) {
                mid = (left + right) / 2;
                int midVal = nums[mid];

                if (midVal <= target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            end = mid;
        }

        if (start != -1) {

            if (start == end && nums[start] == target) {
                bounds[0] = start;
                bounds[1] = start;
            } else if (start != end) {
                bounds[0] = start + (nums[start] == target ? 0 : 1);
                bounds[1] = end - (nums[end] == target ? 0 : 1);
            }

        }

        return bounds;
    }
}
