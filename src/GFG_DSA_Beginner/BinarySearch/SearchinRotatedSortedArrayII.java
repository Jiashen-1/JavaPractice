package GFG_DSA_Beginner.BinarySearch;

public class SearchinRotatedSortedArrayII {
    public boolean search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midValue = nums[mid];

            if (midValue == target) {
                return true;
            }

            int rightValue = nums[right];
            int leftValue = nums[left];

            if (midValue > leftValue) {
                if (target > midValue || target < leftValue)
                    left = mid + 1;
                else
                    right = mid - 1;
            } else if (midValue < rightValue) {
                if (target > rightValue || target < midValue)
                    right = mid - 1;
                else
                    left = mid + 1;
            } else if (midValue == leftValue)
                left++;
            else if (midValue == rightValue)
                right--;
        }

        return false;
    }
}
