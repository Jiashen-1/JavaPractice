package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.StringTokenizer;

class visit{
    int pos;
    int power;
    boolean dir;

    visit(int pos, int power, boolean dir) {
        this.pos = pos;
        this.power = power;
        this.dir = dir;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        visit visit = (visit) o;
        return pos == visit.pos && power == visit.power && dir == visit.dir;
    }

    @Override
    public int hashCode() {
        return Objects.hash(pos, power, dir);
    }
}

public class USACO2024JanuaryBronzeP2Cannonball {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int numberLineLength = Integer.parseInt(t.nextToken());
        int startingLocation = Integer.parseInt(t.nextToken());

        int[][] data = new int[numberLineLength][3];
        Set<visit> visited = new HashSet<>();

        for (int i = 0; i < numberLineLength; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t1.nextToken());
            int b = Integer.parseInt(t1.nextToken());

            data[i][0] = a;
            data[i][1] = b;
        }

        int count = 0;
        int power = 1;
        int next = startingLocation - 1;
        boolean dir = true;
        visit v = new visit(next, power, dir);

        while (next < data.length && next >= 0 && !visited.contains(v)) {
            if (data[next][0] == 0) {
                dir = !dir;
                power += data[next][1];
            } else {
                if (power >= data[next][1] && data[next][2] != 1) {
                    data[next][2] = 1;
                    count++;
                }
            }

            visited.add(v);

            if (dir) {
                next += power;
            } else{
                next -= power;
            }

            v = new visit(next, power, dir);
        }

        System.out.println(count);

    }
}
