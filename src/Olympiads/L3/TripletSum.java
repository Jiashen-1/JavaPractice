package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class TripletSum {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        int[] arr = new int[n];
        int[] new_arr = new int[n + 2];

        StringTokenizer t = new StringTokenizer(reader.readLine());

        for (int i = 0; i < n; i++) arr[i] = Integer.parseInt(t.nextToken());

        new_arr[0] = 0;
        new_arr[1] = 0;
        new_arr[2] = arr[0];
        int[] changes = new int[3];
        for (int i = 3; i < n + 2; i++) {
            new_arr[i] = new_arr[i - 3] + arr[i - 2] - arr[i - 3];
            if (new_arr[i] < 0) changes[i % 3] = Math.max(-new_arr[i], changes[i % 3]);
        }

        for (int i = 0; i < n + 2; i++) new_arr[i] += changes[i % 3];


        if ((new_arr[0] + new_arr[1] + new_arr[2]) > arr[0]) System.out.println("No");
        else {
            System.out.println("Yes");
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < n + 2; i++) s.append(new_arr[i]).append(" ");
            System.out.println(s.toString().strip());
        }
    }
}
