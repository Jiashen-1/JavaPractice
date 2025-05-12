package USACOGuide.BasicCompleteSearch;

import java.io.*;
import java.lang.*;
import java.util.*;

public class CountingLiars {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());

        ArrayList<Cow> data = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            StringTokenizer d = new StringTokenizer(reader.readLine());
            Cow cow = new Cow(d.nextToken(), Integer.parseInt(d.nextToken()));

            data.add(cow);
        }

        Comparator<Cow> comparator = new Comparator<Cow>() {
            @Override
            public int compare(Cow o1, Cow o2) {
                return Integer.compare(o1.val, o2.val);
            }
        };

        data.sort(comparator);

        int min = 1000000000;

        for(int i = 0; i < data.size(); i++) {
            Cow cow = data.get(i);
            int position = cow.val;
            int num = 0;

            for (int j = 0; j < data.size(); j++) {
                Cow cow2 = data.get(j);
                if(j != i) {
                    if (cow2.val > position && cow2.dir.equals("G")) {
                        num++;
                    } else if (cow2.val < position && cow2.dir.equals("L")) {
                        num++;
                    }
                }
            }

            if (num < min) {
                min = num;
            }
        }

        System.out.println(min);
    }
}

class Cow {
    public int val;
    public String dir;

    public Cow(String dir, int val) {
        this.val = val;
        this.dir = dir;
    }
}