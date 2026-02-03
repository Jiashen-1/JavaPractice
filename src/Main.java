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
            for(int i : piece) {
                s.append(i).append(" ");
            }
            System.out.println(s.toString().strip());
        } else {
            System.out.println(-1);
        }
    }
}