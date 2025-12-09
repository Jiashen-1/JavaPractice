package Olympiads.L3.Misc;

import java.io.*;
import java.util.*;

public class ReverseSubstringPartitioning {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        String s = reader.readLine();
        if (s.charAt(0) == s.charAt(N - 1)) {
            int sub = 0;
            for(int i = 0; i < N; i++) {
                int before = i - 1 >= 0 ? i - 1 : N - 1;
                if (s.charAt(i) == s.charAt(before)) {
                    sub++;
                }
            }

            System.out.println(N - sub > 0 ? N - sub : 1);
        } else System.out.println(N);
    }
}