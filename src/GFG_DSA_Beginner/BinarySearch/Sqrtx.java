package GFG_DSA_Beginner.BinarySearch;

/*
Given a non-negative integer x, return the square root of x rounded down to the nearest integer. The returned integer
 should be non-negative as well.

You must not use any built-in exponent function or operator.
 */

public class Sqrtx {
    public int mySqrt(int x) {
        if (x == 0 || x == 1) {
            return x;
        }

        int left = 0;
        int right = x;
        int mid = 0;
        long pow = 0;

        while (left <= right) {
            mid = (left + right) / 2;
            pow = (long) mid * mid;

            if (pow == x) {
                return mid;
            } else if (pow > x) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return pow > x ? mid - 1 : mid;
    }
}
