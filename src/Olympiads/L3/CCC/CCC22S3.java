package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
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

/*
Another implementation

import java.io.*;
import java.util.*;

public class Main {
    static int g(StringTokenizer t) {return Integer.parseInt(t.nextToken());}
    static int N, M;
    static long K;

    static int getNext(int curr) {
        if (curr + 1 == M + 1) return 1;
        else return curr + 1;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        N = g(t); M = g(t);
        K = Long.parseLong(t.nextToken()) - N;
        int[] piece = new int[N];
        Arrays.fill(piece, 1);
        int curr = 1;

        if (K + N < N) { System.out.println(-1); return; }

        for (int i = 0; i < N; i++) {
            int value = Math.min(i, M - 1);

            if (K > value) {
                K -= value;
                piece[i] = curr;
            } else if (K == value) {
                piece[i] = curr;
                Arrays.fill(piece, i + 1, N, curr);
                K -= value;
                break;
            } else {
                piece[i] = piece[i - Math.toIntExact(K) - 1];
                Arrays.fill(piece, i + 1, N, piece[i]);
                K = 0;
                break;
            }

            curr = getNext(curr);
        }

        if (K == 0) {
            StringBuilder s = new StringBuilder();
            for(int i : piece) s.append(i).append(" ");
            System.out.println(s.toString().strip());
        } else System.out.println(-1);
    }
}
 */