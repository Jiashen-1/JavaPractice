package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

class Node {
    String id;
    private final ArrayList<Node> pointers = new ArrayList<>();

    Node(String id) {
        this.id = id;
    }

    void add(Node a) {
        pointers.add(a);
    }

    ArrayList<Node> get() {
        return pointers;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return Objects.equals(id, node.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

public class CCC05S4 {
    static HashSet<Integer> depth = new HashSet<>();
    static int count = 0;

    public static void run(Node parent, int d) {
        count = Math.max(count, d);
        for (Node i : parent.get()) {
            run(i, d + 1);
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int l = Integer.parseInt(reader.readLine());

        for (int i = 0; i < l; i++) {
            int strat = Integer.parseInt(reader.readLine());
            Node[] s = new Node[strat];
            HashMap<String, Integer> idx = new HashMap<>();

            for (int j = 0; j < strat; j++) {
                String d = reader.readLine();
                if (!idx.containsKey(d)) {
                    s[j] = new Node(d);
                    idx.put(d, j);
                } else {
                    s[j] = s[idx.get(d)];
                }
            }
            Node parent = s[strat - 1];

            HashSet<Node> visited = new HashSet<>();
            visited.add(s[strat - 1]);
            for (int j = strat - 1; j >= 0; j--) {
                if (!visited.contains(s[j])) {
                    s[j + 1].add(s[j]);
                    visited.add(s[j]);
                }
            }

            run(parent, 0);
            System.out.println(strat * 10 - count * 20);
            count = 0;
            depth = new HashSet<>();
        }
    }
}
