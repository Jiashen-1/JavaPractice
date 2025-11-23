package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class CCC19S2 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(reader.readLine());
        boolean[] sieve = new boolean[2000001];
        sieve[0] = true;
        sieve[1] = true;
        ArrayList<Integer> a = new ArrayList<>();

        for (int i = 2; i < 2000001; i++) {
            if (!sieve[i]) {
                a.add(i);
                if ((long) i * i <= 2000000) for (int j = i * i; j < 2000001; j += i) sieve[j] = true;
            }
        }

        for (int i = 0; i < T; i++) {
            int n = Integer.parseInt(reader.readLine());

            for (Integer integer : a) {
                int need = n * 2 - integer;
                if (need <= 2000000 && !sieve[need]) {
                    System.out.println(need + " " + integer);
                    break;
                }
            }
        }
    }
}
