import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("tttt.in"));//new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        ArrayList<pair> data = new ArrayList<>();
        Set<int[]> explored = new HashSet<>();
        int time = 0;
        int[] pos = {0,0};
        for (int i = 0; i < n; i++) {
            StringTokenizer d = new StringTokenizer(reader.readLine());
            String direction = d.nextToken();
            int amount = Integer.parseInt(d.nextToken());

            for (int j = 0; j < amount; j++) {
                time++;

                explored.add(pos);
            }
        }
    }
}

class pair {
    private int b;
    private String a;
    public pair(String a, int b) {
        this.a = a;
        this.b = b;
    }

    public int getSteps() {
        return b;
    }

    public String getDirection() {
        return this.a;
    }
}