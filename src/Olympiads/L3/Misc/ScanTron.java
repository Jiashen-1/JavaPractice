package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ScanTron {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        String ans = reader.readLine(), william = reader.readLine();;

        int start = 0;

        for (int i = N - 2; i >= 0; i--) {if (ans.charAt(i) == william.charAt(i)) start++; }

        int max = start;

        for (int i = N - 2; i >= 0; i--) {
            if (ans.charAt(i) == william.charAt(i)) start--;
            if (ans.charAt(i + 1) == william.charAt(i)) start++;
            max = Math.max(max, start);
        }

        System.out.println(max);
    }
}
