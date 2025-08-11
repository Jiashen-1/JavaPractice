package GFG_DSA_Beginner.SlidingWindow;

// Given a string s, find the length of the longest substring with all distinct characters.

import java.util.HashSet;
import java.util.Set;

public class longestUniqueSubstr {
    public int longestUniqueSubstr(String s) {
        // code here
        Set<Character> data = new HashSet<>();
        int left = -1;
        int right = 0;
        int max = 1;

        while (right < s.length()) {
            Character next = s.charAt(right);
            while(data.contains(next)) {
                ++left;
                Character leftNext = s.charAt(left);
                data.remove(leftNext);
            }
            data.add(next);
            max = Math.max(data.size(), max);
            right++;
        }

        return max;
    }
}
