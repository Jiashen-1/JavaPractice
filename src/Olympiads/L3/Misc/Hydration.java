package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Hydration {
    static int K;
    static ArrayList<Integer> cows;
    static ArrayList<Integer> trough;
    static int M;

    public static int counter(int N) {
        int earlyTrough = 0;
        int used = 0;
        int count = 0;

        for (int cow : cows) {
            int troughHeight = trough.get(earlyTrough);
            if (troughHeight <= cow && troughHeight >= cow - K && used < N) {
                used++;
                count++;
            } else {
                if (earlyTrough < M - 1) {
                    earlyTrough++;
                    troughHeight = trough.get(earlyTrough);
                    while (earlyTrough < M - 1 && !(troughHeight <= cow && troughHeight >= cow - K)) {
                        earlyTrough++;
                        troughHeight = trough.get(earlyTrough);
                    }

                    if ((troughHeight <= cow && troughHeight >= cow - K)) {
                        used = 1;
                        count++;
                    } else {
                        used = 0;
                    }
                }
            }
        }

        return count;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken());
        M = Integer.parseInt(t.nextToken());
        K = Integer.parseInt(t.nextToken());
        cows = new ArrayList<>();
        trough = new ArrayList<>();

        for (int i = 0; i < N; i++) cows.add(Integer.parseInt(reader.readLine()));
        for (int i = 0; i < M; i++) trough.add(Integer.parseInt(reader.readLine()));
        cows.sort(Comparator.naturalOrder());
        trough.sort(Comparator.naturalOrder());

        int left = 1;
        int right = N;

        while (left < right) {
            int mid = (left + right) / 2;
            int count = counter(mid);

            if (count < N) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        if (counter(left) == N) {
            System.out.println(left);
        } else {
            System.out.println(-1);
        }
    }
}
