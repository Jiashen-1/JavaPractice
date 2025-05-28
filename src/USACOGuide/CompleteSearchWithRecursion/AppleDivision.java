package USACOGuide.CompleteSearchWithRecursion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class AppleDivision {
    private static int n;
    private static long[] vals;

    private static long find(ArrayList<Long> group1, ArrayList<Long> group2, int next, long sum1, long sum2) {
        if (next == n) {
            return Math.abs(sum2 - sum1);
        }

        ArrayList<Long> new1 = new ArrayList<>(group1);
        new1.add(vals[next]);
        ArrayList<Long> new2 = new ArrayList<>(group2);
        new2.add(vals[next]);

        return Math.min(
                find(new1, new ArrayList<Long>(group2), next + 1, sum1 + vals[next], sum2),
                find(new ArrayList<Long>(group1), new2, next + 1, sum1, sum2 + vals[next])
        );
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(reader.readLine());
        StringTokenizer apples = new StringTokenizer(reader.readLine());
        vals = new long[n];

        for (int i = 0; i < n; i++) {
            vals[i] = Integer.parseInt(apples.nextToken());
        }

        System.out.println(find(new ArrayList<Long>(), new ArrayList<Long>(), 0, 0, 0));
    }
}