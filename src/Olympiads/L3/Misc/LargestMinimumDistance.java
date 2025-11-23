package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.StringTokenizer;

public class LargestMinimumDistance {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken());
        int M = Integer.parseInt(t.nextToken());
        ArrayList<Integer> seats = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            seats.add(Integer.parseInt(reader.readLine()));
        }
        seats.sort(Comparator.naturalOrder());


        int left = 0;
        int right = 1000000000;

        while (left < right) {
            int mid = (left + right) / 2;

            int count = 1;
            int dis = 0;

            for (int i = 1; i < N; i++) {
                dis += seats.get(i) - seats.get(i - 1);

                if (dis >= mid) {
                    count++;
                    dis = 0;
                }
            }

            if (count >= M) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        System.out.println(left - 1);
    }
}
