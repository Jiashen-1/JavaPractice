package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class TheLostCow {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("lostcow.in"));
        int[] data = Arrays.stream(reader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        PrintWriter writer = new PrintWriter("lostcow.out");
        int origin = data[0];
        int john = data[0];
        int bessie = data[1];
        int sa = 1;
        int count = 0;

        while (true) {
            count += Math.abs(john - origin);
            john = origin;
            count += Math.abs(sa);
            john += sa;
            
            if (bessie >= Math.min(john, origin) && bessie <= Math.max(john, origin)) {
                count -= Math.abs(john - bessie);
                break;
            }
            sa = -(sa * 2);
        }

        System.out.println(count);
        reader.close();
        writer.println(count);
        writer.close();
    }
}

