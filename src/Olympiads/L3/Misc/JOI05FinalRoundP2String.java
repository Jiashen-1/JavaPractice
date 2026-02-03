package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class JOI05FinalRoundP2String {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        String s = reader.readLine();

        for (int i = 0; i < n; i++) {
            int before = 0;
            StringBuilder str = new StringBuilder();
            for (int j = 1; j < s.length(); j++) {
                if (s.charAt(j) != s.charAt(j - 1)) {
                    str.append(j - before).append(s.charAt(j - 1));
                    before = j;
                }
            }
            str.append(s.length() - before).append(s.charAt(s.length() - 1));
            s = str.toString();
        }
        System.out.println(s);
    }
}
