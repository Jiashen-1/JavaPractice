package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC07J5 {
    static int A, B, N, size;
    static HashMap<Integer, Long>[] map;
    static ArrayList<Integer> motels;

    static long calculate(int motel, int curr) {
        HashMap<Integer, Long> currMap = map[motel];
        if (currMap.containsKey(curr)) return currMap.get(curr);

        if (motel == size - 1) {
            if (curr >= A && curr <= B) currMap.put(curr, 1L);
            else currMap.put(curr, 0L);
            return currMap.get(curr);
        }

        int diff = motels.get(motel + 1) - motels.get(motel);

        if (curr < A) {
            if (curr + diff <= B) {
                currMap.put(curr, calculate(motel + 1, curr + diff));
            } else currMap.put(curr, 0L);
        }
        else if (curr <= B && curr + diff <= B) currMap.put(curr,
                calculate(motel + 1, curr + diff) + calculate(motel + 1, diff));
        else currMap.put(curr, calculate(motel + 1, diff));

        return map[motel].get(curr);
    }

    public static void main(String[] args) throws Exception {
        motels = new ArrayList<>(List.of(0, 990, 1010, 1970, 2030, 2940, 3060, 3930, 4060, 4970,
                5030, 5990, 6010, 7000));
        A = Integer.parseInt(reader.readLine());
        B = Integer.parseInt(reader.readLine());
        N = Integer.parseInt(reader.readLine());
        for (int i = 0; i < N; i++) {
            int a = Integer.parseInt(reader.readLine());
            motels.add(a);
        }
        motels.sort(Comparator.naturalOrder());
        size = motels.size();
        map = new HashMap[size];
        for (int i = 0; i < size; i++) {
            map[i] = new HashMap<>();
        }

        System.out.println(calculate(0, 0));
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}