package USACOGuide.Bronze.Simulation;


import java.util.*;
import java.io.*;
import java.lang.*;

public class MilkMeasurement {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("measurement.in"));//new InputStreamReader(System.in));
        HashMap<String, Integer> data = new HashMap<>();
        data.put("Bessie", 7);
        data.put("Elsie", 7);
        data.put("Mildred", 7);
        int n = Integer.parseInt(reader.readLine());
        ArrayList<String[]> d = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String command = reader.readLine();
            d.add(command.split(" "));
        }
        reader.close();

        Comparator<String[]> a = new Comparator<String[]>() {
            @Override
            public int compare(String[] o1, String[] o2) {
                return Integer.compare(Integer.parseInt(o1[0]), Integer.parseInt(o2[0]));
            }
        };

        d.sort(a);
        ArrayList<String> curr = refresh(data);
        int count = 0;

        for(String[] i : d) {
            int num = data.get(i[1]) + Integer.parseInt(i[2]);
            System.out.println(num + "|" + i[1]);
            data.replace(i[1], num);
            ArrayList<String> newCurr = refresh(data);

            if(!curr.equals(newCurr)) {
                count++;
            }

            curr = newCurr;
        }

        PrintWriter writer = new PrintWriter("measurement.out");
        writer.println(count);
        writer.close();
    }

    private static ArrayList<String> refresh(HashMap<String, Integer> data) {
        ArrayList<String> curr = new ArrayList<>();
        int best = data.values().stream().mapToInt(i -> i).max().orElse(-1);

        data.forEach((name, val) -> {
            if (val == best) {
                curr.add(name);
            }
        });

        return curr;
    }
}
