import java.io.*;
import java.lang.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        HashMap<String, String[]> data = new HashMap<>();

        //add thtE DATATATATATATTAA
        data.put("N", new String[]{"E", "W", "Y", "P"});
        data.put("E", new String[]{"N", "S", "X", "P"});
        data.put("S", new String[]{"E", "W", "Y", "N"});
        data.put("W", new String[]{"N", "S", "X", "N"});
        // ben?

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        ArrayList<Cow> cows = new ArrayList<>();
        PriorityQueue<Cow> q = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            StringTokenizer cow = new StringTokenizer(reader.readLine());
            cows.add(new Cow(cow.nextToken(), Integer.parseInt(cow.nextToken()), Integer.parseInt(cow.nextToken())));
        }

        for (Cow cow1 : cows) {
            String[] checking = data.get(cow1.dir);

            String f1 = checking[0];
            String f2 = checking[2];
            String where = checking[4];
            String whereD = checking[5];

            for (Cow cow2: cows) {
                if (whereD.equals("P")) {
                    if (getter(where, cow1) > getter(where, cow2)) {
                        if (
                                (getterOppose(where, cow2) > getterOppose(where, cow1) && cow2.dir.equals(f1)) ||
                                (getterOppose(where, cow2) < getterOppose(where, cow1) && cow2.dir.equals(f2))
                        ) {
                            int conflictPoint;
                        }
                    };
                } else {
                    return getter(where, target) < getter(where, origin);
                }
            }
        }
    }

    static int getter(String where, Cow cow) {
        if (where.equals("X")) {
            return cow.x;
        } else {
            return cow.y;
        }
    }

    static int getterOppose(String where, Cow cow) {
        if (where.equals("Y")) {
            return cow.x;
        } else {
            return cow.y;
        }
    }
}

class Cow implements Comparable<Cow> {
    public String dir;
    public int x;
    public int y;
    public int distanceComparable;

    public Cow(String dir, int x, int y,Integer distanceComparable) {
        this.dir = dir;
        this.x = x;
        this.y = y;
        this.distanceComparable = distanceComparable != null ? distanceComparable : 10^6;
    }

    public int distanceTo(int x1, int y1) {
        return Math.abs(x1 - x) + Math.abs(y1 - y);
    }

    @Override
    public int compareTo(Cow o) {
        return Integer.compare(distanceComparable, o.distanceComparable);
    }
}
