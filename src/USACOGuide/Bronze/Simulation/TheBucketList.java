package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class TheBucketList {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("blist.in"));//new InputStreamReader(System.in));
        PrintWriter writer = new PrintWriter("blist.out");
        int cowNum = Integer.parseInt(reader.readLine());
        int totalBucks = 0;
        int usingBucks = 0;
        int bucksA = 0;
        ArrayList<int[]> data = new ArrayList<>();

        for (int i = 0; i < cowNum; i++) {
            StringTokenizer a = new StringTokenizer(reader.readLine());
            int s = Integer.parseInt(a.nextToken());
            int t = Integer.parseInt(a.nextToken());
            int b = Integer.parseInt(a.nextToken());
            data.add(new int[]{s,t,b});
        }
        reader.close();

        int min = data.stream().map(n -> n[0]).min(Integer::compare).get();
        int max = data.stream().map(n -> n[0]).max(Integer::compare).get();

        for(int i = min; i <= max; i++) {
            int[] cowEnd = {};
            int[] cowStart = {};

            for (int[] das : data) {
                if (das[0] == i) {
                    cowStart = das;
                } else if(das[1] == i) {
                    cowEnd = das;
                }
            }

            if (cowEnd.length > 0) {
                int buckets = cowEnd[2];
                usingBucks -= buckets;
                bucksA += buckets;
            } else if (cowStart.length > 0) {
                int buckets = cowStart[2];
                if (bucksA >= buckets) {
                    bucksA -= buckets;
                    usingBucks += buckets;
                } else {
                    usingBucks += bucksA + (buckets - bucksA);
                    totalBucks += (buckets - bucksA);
                    bucksA = 0;
                }
            }
        }

        System.out.println(totalBucks);
        writer.println(totalBucks);
        writer.close();
    }
}

