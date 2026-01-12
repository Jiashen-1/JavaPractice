package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class BobsMaximalSequenceSum {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        int[] f = new int[N];
        int[] seq = Arrays.stream(reader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        long count = seq[0];

        if (N - 1 >= 0) System.arraycopy(seq, 0, f, 1, N - 1);

        f[0] = seq[0];

        for(int i = 2; i < N; i++) {
            if (Math.max(f[i], f[i - 1]) > seq[i - 1]) {
                if (f[i] > f[i - 1]) f[i] = f[i] - 1;
                else f[i - 1] = f[i];
            }
            count += f[i - 1];
        }

        System.out.println(count + f[N - 1]);
    }
}
