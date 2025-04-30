import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("tttt.in"));//new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        ArrayList<pair> data = new ArrayList<>();
        HashMap<int[], Integer> exploreData = new HashMap<>();
        int time = 0;
        int[] pos = {0,0};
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

                exploreData.put(pos, time);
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