package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class CCC22S3 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer nmk = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(nmk.nextToken());
        int m = Integer.parseInt(nmk.nextToken());
        long k = Long.parseLong(nmk.nextToken());

        if (k < n) { System.out.println(-1); return; }

        long sum = n;
        int curr = 0;
        int left = 0;
        int right = 0;

        int[] l = new int[n];

        while (right < n) {
            int next = curr + 1 > m ? 1 : curr + 1;

            if (sum + right - left > k) {
                long difference = k - sum;
                l[right] = l[Math.toIntExact(right - difference - 1)];
                sum = k;
            } else if (sum + right - left < k) {
                l[right] = next;
                sum += (right - left);
            } else if (sum == k) {
                if (right != 0) l[right] = l[right - 1];
                else l[right] = next;
            } else {
                l[right] = next;
                sum = k;
            }
            curr = next;
            right++;

            if (right - left >= m) left++;
        }

        if (sum != k) { System.out.println(-1); }
        else {
            StringBuilder s = new StringBuilder();
            for (int j : l) s.append(j).append(" ");
            System.out.println(s.toString().strip());
        }
    }
}
