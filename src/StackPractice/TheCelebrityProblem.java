package StackPractice;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class TheCelebrityProblem {
    public static int celebrity(int[][] mat) {
        //        // a, b
        //        // If A knows B, then A can’t be a celebrity. Discard A, and B may be celebrity.
        // If A doesn’t know B, then B can’t be a celebrity. Discard B, and A may be celebrity.

        Deque<Integer> q = new ArrayDeque<>();

        for(int i = 0; i < mat.length; i++) {
            q.add(i);
        }

        while (q.size() >= 2) {
            int next1 = q.pop();
            int next2 = q.pop();

            if (mat[next1][next2] == 1) {
                q.add(next2);
            } else {
                q.add(next1);
            }
        }

        int count = 0;
        int person = q.pop();

        for (int i = 0; i < mat.length; i++) {
            if (mat[i][person] == 1) {
                count++;
            }
        }

        if (count == mat.length && Arrays.stream(mat[person]).sum() == 1) {
            return person;
        }

        return -1;
    }
}
