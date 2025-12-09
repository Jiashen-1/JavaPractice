package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

record InputOutput(String a, int b) {}

public class ReverseEngineering {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(reader.readLine());

        for (int i = 0; i < T; i++) {
            reader.readLine();
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());
            ArrayList<InputOutput> a = new ArrayList<>();

            for (int j = 0; j < M; j++) {
                StringTokenizer k = new StringTokenizer(reader.readLine());
                a.add(new InputOutput(k.nextToken(), Integer.parseInt(k.nextToken())));
            }
            int elseValue = -1;
            loop:
            for (int j = 0; j < N; j++) {
                Set<Character> vFor1s = new HashSet<>();
                Set<Character> vFor2s = new HashSet<>();

                for (InputOutput k : a) {
                    char target = k.a().charAt(j);
                    if (k.b() == 1) vFor1s.add(target);
                    else vFor2s.add(target);
                }

                if (vFor1s.size() >= 2) {
                    if (elseValue == -1) elseValue = 1;
                    else if (elseValue != 1) {
                        System.out.println("LIE");
                        break loop;
                    }
                } else if (vFor2s.size() >= 2) {
                    if (elseValue == -1) elseValue = 2;
                    else if (elseValue != 2) {
                        System.out.println("LIE");
                        break loop;
                    }
                }
            }
            System.out.println("OK");
        }
    }
}
