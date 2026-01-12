package Olympiads.L3.USACO;

import java.io.*;
import java.util.*;

public class ChipExchange {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(reader.readLine());
        // max of converting b to a and A additional chips
        for (int i = 0; i < T; i++) {
            long[] nums = Arrays.stream(reader.readLine().split(" ")).mapToLong(Long::parseLong).toArray();
            long A = nums[0], B = nums[1], C_A = nums[2], C_B = nums[3], f_A = nums[4];

            //how much rn
            A += (B / C_B)*C_A;
            B -= (B / C_B)*C_B;
            long need = f_A - A;

            if (need > 0) {
                //using Bs
                //calculate amount of C_A needed
                long c_a_needed = need % C_A == 0 ? need / C_A : need / C_A + 1;
                long bs_needed = c_a_needed*C_B - B;
                if (need - (c_a_needed - 1)*C_A > 0) bs_needed += need - (c_a_needed - 1)*C_A - 1;
                // a C
                long a_c = need - 1 + C_B - B;
                System.out.println(Math.max(Math.max(need, bs_needed), a_c));
            } else {
                System.out.println(0);
            }
        }
    }
}