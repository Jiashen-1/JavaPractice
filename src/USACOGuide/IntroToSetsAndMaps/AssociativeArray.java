package USACOGuide.IntroToSetsAndMaps;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class AssociativeArray {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(reader.readLine());
        HashMap<Long, Long> data = new HashMap<>();

        for (long i = 0; i < n; i++) {
            StringTokenizer q = new StringTokenizer(reader.readLine());
            long command = Long.parseLong(q.nextToken());
            long next = Long.parseLong(q.nextToken());
            if (command == 0) {
                if (data.containsKey(next)) {
                    data.replace(next, Long.parseLong(q.nextToken()));
                } else {
                    data.put(next, Long.parseLong(q.nextToken()));
                }
            } else {
                System.out.println(data.get(next) == null ? 0 : data.get(next));
            }
        }
    }
}