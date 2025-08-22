package GFG_DSA_Beginner.BinarySearch;

public class FindMinimuminRotatedSortedArray {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int minimum = Integer.MAX_VALUE;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] >= nums[left]) {
                minimum = Math.min(minimum, nums[left]);
                left = mid + 1;
            } else {
                minimum = Math.min(nums[mid], minimum);
                right = mid - 1;
            }
        }

        return minimum;
    }
}
