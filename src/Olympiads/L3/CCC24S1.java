package Olympiads.L3;

import java.io.*;
import java.util.*;

public class CCC24S1 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        int[] hats = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            hats[i] = Integer.parseInt(reader.readLine());
        }

        int count = 0;

        for (int i = 1; i <= n / 2; i++) {
            int opposite = i + n / 2;
            if (hats[opposite] == hats[i]) {
                count += 2;
            }
        }

        System.out.println(count);
    }
}
