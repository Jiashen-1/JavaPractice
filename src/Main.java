import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("measurement.in"));//new InputStreamReader(System.in));
        HashMap<String, Integer> data = new HashMap<>();
        data.put("Bessie", 7);
        data.put("Elsie", 7);
        data.put("Mildred", 7);
        data.put("bob", 7);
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
        int max = Integer.parseInt(d.get(d.size()-1)[0]);
        ArrayList<String> curr = new ArrayList<>();
        int count = 0;

        for(String[] i : d) {
            int num = data.get(i[1]) + Integer.parseInt(i[2]);
            System.out.println(num + "|" + i[1]);
            data.replace(i[1], num);
            int numCurr = 7;

            if (!curr.isEmpty()) {
               numCurr = data.get(curr.get(0));
            }
            if (num > numCurr) {
                count += 1;
                curr.clear();
                curr.add(i[1]);
            } else if (num == numCurr && Integer.parseInt(i[2]) != 0) {
                count += 1;
                curr.add(i[1]);
            } else if (num < numCurr && curr.contains(i[1])) {
                count += 1;
                curr.remove(i[1]);
            }
        }

        PrintWriter writer = new PrintWriter("measurement.out");
        writer.println(count);
        writer.close();
    }
}
