package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class CCC16J4 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int[] a = Arrays.stream(reader.readLine().split(":")).mapToInt(Integer::parseInt).toArray();
        int hour = a[0];
        int min = a[1];

        for (int i = 0; i < 120; i++) {
            if ((hour >= 7 && hour < 10) || (hour >= 15 && hour < 19)) {
                min += 2;
            } else {
                min++;
            }
            hour += min / 60;
            min %= 60;
            hour %= 24;
        }

        System.out.printf("%02d:%02d", hour, min);
    }
}
