package GFG_DSA_Beginner.SlidingWindow;

/*
Given a string s and an integer k. You can choose any string character in one operation and change it to any other uppercase English character.
You can perform this operation at most k times.
Return the length of the longest substring containing the same letter you can get after performing the above operations.
 */

import java.util.Arrays;

public class characterReplacement {
    public static void main(String[] args) {
        System.out.println(characterReplacement("ABFEEEE", 1));
    }

    static int characterReplacement(String s, int k) {
        // code here

        int left = -1;
        int longest = 1;
        int[] chars = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char next = s.charAt(i);
            chars[next - 'A']++;

            int max = Arrays.stream(chars).max().orElse(0);
            int sum = i - left;

            if (max > 0 && sum - max > k) {
                while ((i - left) - Arrays.stream(chars).max().orElse(0) > k) {
                    left++;
                    char l = s.charAt(left);
                    chars[l - 'A']--;
                }
            }

            longest = Math.max(longest, i - left);
        }

        return longest;
    }
}
