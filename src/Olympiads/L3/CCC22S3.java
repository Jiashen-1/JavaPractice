package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC22S3 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer nmk = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(nmk.nextToken());
        int m = Integer.parseInt(nmk.nextToken());
        int k = Integer.parseInt(nmk.nextToken());

        if (k < n) { System.out.println(-1); return; }

        int sum = n;
        int curr = 1;
        int left = 0;
        int right = 0;

        int[] l = new int[n];

        while (right < n) {
            int next = curr + 1 > m ? 1 : curr + 1;

            if (sum + right - left > k) {
                int difference = k - sum;
                if (difference < right - left + 1) {
                    l[right] = l[right - difference - 1];
                } else { System.out.println(-1); return; }
            } else if (sum + right - left < k) {
                l[right] = next;
                sum += right - left;
            }

            right++;
        }
    }
}
