package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;
//https://dmoj.ca/problem/ahscc1p4

public class CyclicSorting {
    static int N, Q;
    static PriorityQueue<int[]> q;
    static int[] arr;

    static int getModded(int a) {
        if (a < 0) return N + a;
        return a % N;
    }

    static int getSmallest() {
        int smallest = -1;
        while (smallest == -1) {
            int[] next = q.peek();
            if (next[1] == arr[next[0]]) smallest = next[0];
            else q.poll();
        }
        return smallest;
    }

    public static void main(String[] args) throws Exception {
        get();
        N = g(); Q = g();
        get();
        arr = new int[N];
        int decreasingCount = 0;

        q = new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[1]).thenComparing(a -> a[0]));

        for (int i = 0; i < N; i++) {
            int a = g();
            arr[i] = a;
            q.add(new int[]{i, a});
        }

        for (int i = 0; i < N; i++) {
            if (arr[getModded(i)] < arr[getModded(i - 1)]) {
                decreasingCount++;
            }
        }

        for (int i = 0; i < Q; i++) {
            get();
            int index = g() - 1, val = g();

            int prev = getModded(index - 1);
            int next = getModded(index + 1);

            if (arr[index] < arr[prev]) decreasingCount--;
            if (N > 2 && arr[next] < arr[index]) decreasingCount--;

            q.add(new int[]{index, val});
            arr[index] = val;

            if (arr[index] < arr[prev]) decreasingCount++;
            if (N > 2 && arr[next] < arr[index]) decreasingCount++;

            int smallest = getSmallest();
            if (decreasingCount == 1) System.out.println(Math.min(smallest, N - smallest));
            else if (N == 1) System.out.println(0);
            else System.out.println(-1);
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}