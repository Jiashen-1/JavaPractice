package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CCC22S1 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(reader.readLine());

        int fives = num / 5 + 1;
        int count = 0;

        for (int i = 0; i < fives; i++) {
            int fours = (num - i * 5) / 4;
            if (i*5 + fours*4 == num) count++;
        }
        System.out.println(count);
    }
}
