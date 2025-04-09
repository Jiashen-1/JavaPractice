package StackPractice;
import java.util.Deque;
import java.util.ArrayDeque;

public class ImplementQueueWithStack {
    Deque<Integer> s1 = new ArrayDeque<Integer>();
    Deque<Integer> s2 = new ArrayDeque<Integer>();

    int dequeue() {
        // code here
        int amount = s1.size() - 1;

        for (int i = 0; i < amount; i++) {
            s2.add(s1.pop());
        }

        int num = s1.pop();

        while(!s2.isEmpty()) {
            s1.add(s2.pop());
        }

        return num;
    }

    void enqueue(int x) {
        for (int i = 0; i < s1.size(); i++) {
            s2.add(s1.pop());
        }
        // code here
        s1.add(x);
        for (int i = 0; i < s2.size(); i++) {
            s1.add(s2.pop());
        }
    }
}
