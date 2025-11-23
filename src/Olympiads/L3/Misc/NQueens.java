package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;

public class NQueens {
    static int N;

    static boolean validDiagonal(HashSet<Pair> queens, Pair queen) {
        for(Pair i : queens) {
            if (Math.abs(queen.a() - i.a()) == Math.abs(queen.b() - i.b())) {
                return false;
            }
        }

        return true;
    }

    static int dfs(int n, HashSet<Pair> queens, boolean[] rows) {
        if (n == N) return 1;

        int count = 0;

        for (int i = 0; i < N; i++) {
            Pair q = new Pair(n, i);
            if (!rows[i] && validDiagonal(queens, q)) {
                boolean[] nRows = rows.clone();
                nRows[i] = true;
                queens.add(q);
                count += dfs(n + 1, queens, nRows);
                queens.remove(q);
            }
        }
        
        return count;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(reader.readLine());

        int c = 0;

        for (int i = 0; i < N; i++) {
            HashSet<Pair> t = new HashSet<>();
            t.add(new Pair(0, i));
            boolean[] r = new boolean[N];
            r[i] = true;
            c += dfs(1, t, r);
        }

        System.out.println(c);
    }
}
