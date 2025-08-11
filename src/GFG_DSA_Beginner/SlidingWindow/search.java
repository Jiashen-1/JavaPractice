package GFG_DSA_Beginner.SlidingWindow;

/*
Given a word pat and a text txt. Return the count of the occurrences of anagrams of the word in the text.
 */

import java.util.Arrays;

public class search {
    public static void main(String[] args) {
        System.out.println(search("aaba", "aabaabaa"));
    }

    static int search(String pat, String txt) {
        // code here

        int[] original = new int[26];
        int[] current = new int[26];
        int count = 0;

        for (int i = 0; i < pat.length(); i++) {
            ++original[pat.charAt(i) - 'a'];
            ++current[txt.charAt(i) - 'a'];
        }

        if (Arrays.equals(current, original)) {
            ++count;
        }

        for (int i = pat.length(); i < txt.length(); i++) {
            ++current[txt.charAt(i) - 'a'];
            --current[txt.charAt(i - pat.length()) - 'a'];

            if (Arrays.equals(current, original)) {
                ++count;
            }
        }

        return count;
    }
}
