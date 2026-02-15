package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

//https://dmoj.ca/problem/cchange
public class CoinChange {
    public static void main(String[] args) throws Exception {
        int x = nextInt();
        int n = nextInt();
        int[] dp = new int[10001];
        Arrays.fill(dp, x + 1);
        dp[0] = 0;

        int[] coins = new int[n];
        for (int i = 0; i < n; i++) {
            int coin = nextInt();
            coins[i] = coin;
            dp[coin] = 1;
        }

        for (int i = 1; i < 10001; i++) {
            for(int coin : coins) {
                if (i - coin >= 0) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        System.out.println(dp[x]);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static int nextInt() throws Exception { return Integer.parseInt(reader.readLine()); }
    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}

/*
Sol 2:
public class CoinChange {
    public static void main(String[] args) throws Exception {
        int x = nextInt();
        int n = nextInt();
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) {
            coins[i] = nextInt();
        }

        int[] dis = new int[10001];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[0] = 0;
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[10001];
        visited[0] = true;
        q.add(0);

        while (!q.isEmpty()) {
            int next = q.poll();
            for(int coin : coins) {
                if (next + coin <= 10000 && !visited[next + coin]) {
                    visited[next + coin] = true;
                    dis[next + coin] = dis[next] + 1;
                    q.add(next + coin);
                }
            }
        }

        System.out.println(dis[x]);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static int nextInt() throws Exception { return Integer.parseInt(reader.readLine()); }
    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
 */
