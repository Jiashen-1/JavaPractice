package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.StringTokenizer;

class FoxlingsDSU {
    public HashMap<Integer, Integer> map = new HashMap<>();

    public int findParent(int x) {
        if (!map.containsKey(x)) {
            map.put(x, x);
        }
        else if (map.get(x) != x) {
            map.put(x, findParent(map.get(x)));
        }

        return map.get(x);
    }

    public void union(int a, int b) {
        int parentA = findParent(a);
        int parentB = findParent(b);

        map.put(parentB, parentA);
    }
}

public class Foxlings {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());

        FoxlingsDSU dsu = new FoxlingsDSU();
        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t1.nextToken()), b = Integer.parseInt(t1.nextToken());
            dsu.union(a, b);
        }
        reader.close();

        HashSet<Integer> diff = new HashSet<>();
        for(int i : dsu.map.keySet()) diff.add(dsu.findParent(i));
        int size = dsu.map.size();

        System.out.println(N - size + diff.size());
    }
}
