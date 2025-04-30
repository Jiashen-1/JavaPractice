import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("mowing.in"));//new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        HashMap<Tuple, Integer> exploreData = new HashMap<>();
        int time = 0;
        int[] pos = {0,0};
        int min = 1000000000;
        exploreData.put(new Tuple(0, 0), 0);
        for (int i = 0; i < n; i++) {
            StringTokenizer d = new StringTokenizer(reader.readLine());
            String direction = d.nextToken();
            int amount = Integer.parseInt(d.nextToken());

            for (int j = 0; j < amount; j++) {
                time++;

                if (direction.equals("N")) {
                    pos[1]++;
                } else if (direction.equals("S")) {
                    pos[1]--;
                } else if (direction.equals("E")) {
                    pos[0]++;
                } else {
                    pos[0]--;
                }

                if (exploreData.containsKey(new Tuple(pos[0], pos[1]))) {
                    int posTime = exploreData.get(new Tuple(pos[0], pos[1]));
                    int t = time - posTime;
                    if (t < min) {
                        min = t;
                    }

                    exploreData.replace(new Tuple(pos[0], pos[1]), time);
                }

                exploreData.put(new Tuple(pos[0], pos[1]), time);
            }
        }

        PrintWriter writer = new PrintWriter("mowing.out");

        if (min == 1000000000) {
            writer.println(-1);
        } else writer.println(min);

        writer.close();
    }
}

class Tuple {
    public final int x;
    public final int y;

    public Tuple(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (o.getClass() == Tuple.class) {
            Tuple b = (Tuple) o;
            return b.x == x && b.y == y;
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return (x*y + y)*(x+y+y);
    }
}