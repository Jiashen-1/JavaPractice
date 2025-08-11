package GFG_DSA_Beginner.SlidingWindow;

/*
Given a string s consisting only lowercase alphabets and an integer k. Find the count of all substrings of length k which have exactly k-1 distinct characters.
 */

public class substrCount {
    public static void main(String[] args) {
        System.out.println(substrCount("smpuwnvhmelwppcskt", 7));
    }

    public static int substrCount(String s, int k) {
        // code here

        int[] charFrequency = new int[26];
        int numDistinct = 0;
        int count = 0;

        for (int i = 0; i < k; i++) {
            char c = s.charAt(i);
            charFrequency[c - 'a']++;

            if (charFrequency[c - 'a'] == 1) {
                numDistinct++;
            }
        }

        if (numDistinct == k - 1) {
            count++;
        }

        for (int i = k; i < s.length(); i++) {
            char nextChar = s.charAt(i);
            char prevChar = s.charAt(i - k);
            charFrequency[prevChar - 'a']--;

            if (charFrequency[prevChar - 'a'] == 0) {
                numDistinct--;
            }

            charFrequency[nextChar - 'a']++;

            if (charFrequency[nextChar - 'a'] == 1) {
                numDistinct++;
            }

            if (numDistinct == k - 1){
                count++;
            }
        }

        return count;
    }
}
