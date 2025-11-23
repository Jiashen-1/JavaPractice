package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class CCC18J3 {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int[] m = Arrays.stream(reader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int[] s = new int[5];
        s[0] = 0;

        for (int i = 1; i < 5; i++) s[i] = s[i - 1] + m[i - 1];

        for (int i = 0; i < 5; i++) {
            StringBuilder b = new StringBuilder();

            for (int j = 0; j < 5; j++) b.append(Math.abs(s[i] - s[j])).append(" ");

            System.out.println(b.toString().strip());
        }
    }
}
