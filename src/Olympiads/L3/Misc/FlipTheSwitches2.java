package Olympiads.L3.Misc;

/*
Megumin is channeling her explosion! The secret to the power level of the resulting explosion is a binary string with
 N digits, each being either 0 or 1. Before the spell is cast, Megumin has the chance to reverse any prefix
 (switches 1 to k 1 < k < N) of the switches in order from prefix of length 1 to length N. Since she wants the
 explosion to be as big as possible, she wants to maximize the numerical value of this string. Can you help her find
  a sequence of reversals such that the numerical value of the resulting string is as large as possible?
Input Specification
The first line will contain an integer N (1 < N < 103). The next line will contain a string of N
 characters, either 0 or 1 .
Output Specification
Output the sequence that achieves the largest possible numerical value of the binary string. The sequence should be a
 binary string of N characters. For every index i (1 < i < N) of the output string, the character at that index
 should be 1 if the prefix from 1 to i should be reversed, and 0 otherwise. If there are multiple sequences that
 work, print any of them.
 */

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class FlipTheSwitches2 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        String s = reader.readLine();
        boolean[] sFinal = new boolean[N];
        int currR = N - 1;
        for(int i = 0; i < N; i++) { if (s.charAt(i) == '1') { currR = i; }}

        while (currR > 0) {
            sFinal[currR] = true;
            while (currR > 0 && s.charAt(currR) == '1') {currR--;}
            sFinal[currR] = true;
            while (currR > 0 && s.charAt(currR) == '0') {currR--;}
        }

        StringBuilder d = new StringBuilder();

        for (int i = 0; i < N; i++) d.append(sFinal[i] ? 1 : 0);

        System.out.println(d.toString());
    }
}
