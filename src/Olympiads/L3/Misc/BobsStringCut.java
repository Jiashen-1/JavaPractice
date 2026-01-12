package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BobsStringCut {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        String S = reader.readLine();
        int[] left = new int[26];
        int[] right = new int[26];
        int max = 0;

        for (int i = 0; i < N; i++) right[S.charAt(i) - 'a']++;

        for (int i = 0; i < N; i++) {
            int count = 0;
            left[S.charAt(i) - 'a']++;
            right[S.charAt(i) - 'a']--;
            for(int j = 0; j < 26; j++) {
                if (left[j] > 0 && right[j] > 0) count++;
            }
            max = Math.max(count, max);
        }

        System.out.println(max);
    }
}
