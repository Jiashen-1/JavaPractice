package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.StringTokenizer;

public class CCC17S2 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int[] result = new int[N];
        int lows = N / 2 + N % 2;

        ArrayList<Integer> nums = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            nums.add(Integer.parseInt(t.nextToken()));
        }

        nums.sort(Comparator.naturalOrder());
        int count = 0;

        for (int i = lows - 1, j = lows; i >= 0; i--, j++) {
            result[count] = nums.get(i);
            if (j < nums.size()) {
                result[count + 1] = nums.get(j);
            }
            count += 2;
        }

        StringBuilder j = new StringBuilder();

        for (int i = 0; i < N; i++) {
            j.append(result[i]).append(" ");
        }
        System.out.println(j.toString().strip());
    }
}
