package StackPractice;

import java.util.*;

public class SoldierAndBananas {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        StringTokenizer b = new StringTokenizer(a.nextLine());
        int k = Integer.parseInt(b.nextToken());
        int n = Integer.parseInt(b.nextToken());
        int w = Integer.parseInt(b.nextToken());

        int multiplier = (w*(w+1))/2;

        int diff = (multiplier*k)-n;

        System.out.println(Math.max(diff, 0));
    }
}