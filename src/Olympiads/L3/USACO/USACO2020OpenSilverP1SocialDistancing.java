package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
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

        Arrays.sort(intervals, Comparator.comparingLong(longs -> longs[0]));

        long left = 1;
        long right = 1000000000000000000L;

        while (left < right) {
            long mid = (left + right) / 2;

            long count = 0;
            long prevIntLast = Long.MIN_VALUE;
            for(long[] interval : intervals) {
                long startAt = Math.max(prevIntLast, interval[0]);
                if (interval[1] >= startAt) {
                    count += (interval[1] - startAt) / mid + 1;
                    prevIntLast = startAt + ((interval[1] - startAt) / mid + 1) * mid;
                }
            }

            if (count >= N) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        System.out.println(left - 1);
    }
}
