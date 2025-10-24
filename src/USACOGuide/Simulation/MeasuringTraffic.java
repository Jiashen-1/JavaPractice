package USACOGuide.Simulation;

import java.util.*;
import java.io.*;

public class MeasuringTraffic {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("src/traffic.in"));//new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        ArrayList<entry> d = new ArrayList<>();
        int[] curr = {0, 999999999};

        for (int i = 0; i < n; i++) {
            StringTokenizer data = new StringTokenizer(reader.readLine());
            String pos = data.nextToken();
            int low = Integer.parseInt(data.nextToken());
            int high = Integer.parseInt(data.nextToken());

            d.add(new entry(pos, low, high));
        }
        reader.close();

        for(int i = d.size() - 1; i >= 0; i--) {
            entry data = d.get(i);
            String pos = data.getT();
            int low = data.getlow();
            int high = data.gethigh();
            if (pos.equals("off")) {
                curr[1] += high;
                curr[0] += low;
            } else if (pos.equals("on")) {
                curr[0] -= high;
                curr[1] -= low;
                curr[0] = Math.max(0, curr[0]);
            } else {
                curr[0] = Math.max(low, curr[0]);
                curr[1] = Math.min(high, curr[1]);
            }
        }

        int[] curr2 = {0, 999999999};

        for(int i = 0; i < n; i++) {
            entry data = d.get(i);
            String pos = data.getT();
            int low = data.getlow();
            int high = data.gethigh();
            if (pos.equals("off")) {
                curr2[1] -= low;
                curr2[0] -= high;
                curr2[0] = Math.max(0, curr2[0]);
            } else if (pos.equals("on")) {
                curr2[0] += low;
                curr2[1] += high;
            } else {
                curr2[0] = Math.max(low, curr2[0]);
                curr2[1] = Math.min(high, curr2[1]);
            }
        }

        PrintWriter printer = new PrintWriter("src/traffic.out");
        System.out.println(curr[0] + " " + curr[1]);
        System.out.println(curr2[0] + " " + curr2[1]);
        printer.println(curr[0] + " " + curr[1]);
        printer.println(curr2[0] + " " + curr2[1]);
        printer.close();
    }
}

class entry {
    private final String t;
    private final int a;
    private final int b;

    public entry(String t, int a, int b) {
        this.t = t;
        this.a = a;
        this.b = b;
    }

    public String getT() {
        return t;
    }
    public int getlow() {
        return a;
    }
    public int gethigh() {
        return b;
    }
}
