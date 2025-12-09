package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TestAnxiety {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Double p = Double.parseDouble(reader.readLine());
        Double n = Double.parseDouble(reader.readLine());

        for (double i = 0; i <= 100; i += 1) {
            if ((n*p + i) / (n + 1) >= 80) {
                System.out.println((int) i);
                return;
            }
        }

        System.out.println(-1);
    }
}
