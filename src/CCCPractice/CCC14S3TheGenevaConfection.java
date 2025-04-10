package CCCPractice;
import java.util.*;

public class CCC14S3TheGenevaConfection {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        int numTests = a.nextInt();

        for (int sdfs = 0; sdfs < numTests; sdfs++) {
            int n = a.nextInt();
            Stack<Integer> top = new Stack<>();
            Stack<Integer> branch = new Stack<>();
            int next = 1;

            for (int i = 1; i <= n; i++) {
                top.add(a.nextInt());
            }

            while (true) {
                if (!top.isEmpty() && top.peek() == next) {
                    top.pop();
                    next++;
                } else if (!branch.isEmpty() && branch.peek() == next) {
                    branch.pop();
                    next++;
                } else if (!top.isEmpty()) {
                    int aasd = top.pop();

                    if(top.isEmpty()) {
                        System.out.println("N");
                        break;
                    }

                    branch.add(aasd);
                } else {
                    System.out.println("N");
                    break;
                }

                if (next == n + 1) {
                    System.out.println("Y");
                    break;
                }
            }
        }
    }
}
