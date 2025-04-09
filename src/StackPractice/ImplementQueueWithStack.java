package StackPractice;
import java.util.Deque;
import java.util.ArrayDeque;

public class ImplementQueueWithStack {
    Deque<Integer> s1 = new ArrayDeque<Integer>();
    Deque<Integer> s2 = new ArrayDeque<Integer>();

    int dequeue() {
        // code here
        if (s1.isEmpty()) {
            return -1;
        }

        while (s1.size() > 1) {
            s2.add(s1.pop());
        }

        int num = s1.pop();

        while (!s2.isEmpty()) {
            s1.add(s2.pop());
        }

        return num;
    }

    void enqueue(int x) {
        while (!s1.isEmpty()) {
            s2.add(s1.pop());
        }
        s1.add(x);
        while (!s2.isEmpty()) {
            s1.add(s2.pop());
        }
    }
}
