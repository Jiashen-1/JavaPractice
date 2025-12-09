package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class USACO2020OpenSilverP1SocialDistancing {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer nm = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(nm.nextToken()), M = Integer.parseInt(nm.nextToken());
        long[][] intervals = new long[M][2];

        for (int i = 0; i < M; i++) {
            StringTokenizer interval = new StringTokenizer(reader.readLine());
            long a = Long.parseLong(interval.nextToken()), b = Long.parseLong(interval.nextToken());
            intervals[i][0] = a;
            intervals[i][1] = b;
        }

        long left = 1;
        long right = 1000000000000000000L;

        while (left < right) {
            long mid = (left + right) / 2;

            int count = 1;
            int currInterval = 0;
            long j = intervals[currInterval][0] + mid;

            for (int i = 0; i < N; i++) {
                if (intervals[currInterval][1] >= j && intervals[currInterval][0] <= j) {
                    count++;
                    j += mid;
                } else {

                }
            }
        }
    }
}
