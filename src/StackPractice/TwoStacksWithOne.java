package StackPractice;
import java.util.*;

public class TwoStacksWithOne {
    private final Stack<Integer> s;
    private final Stack<Integer> temp;
    private int s1End;
    public TwoStacksWithOne() {
        this.s = new Stack<>();
        this.temp = new Stack<>();
        this.s1End = -1;
    }

    // Function to push an integer into the stack1.
    public void push1(int x) {
        // code here
        // remove all the stuff from 2 then put back
        int size = s.size();
        for (int i = s1End + 1; i < size; i++) {
            temp.add(s.pop());
        }
        s.add(x);
        s1End++;

        while (!temp.isEmpty()) {
            s.add(temp.pop());
        }
    }

    // Function to push an integer into the stack2.
    public void push2(int x) {
        // code here
        s.add(x);
    }

    // Function to remove an element from top of the stack1.
    public int pop1() {
        // code here
        if (s1End == -1) {
            return -1;
        } else {
            int size = s.size();
            for (int i = s1End + 1; i < size; i++) {
                temp.add(s.pop());
            }
            int num = s.pop();
            s1End--;
            while (!temp.isEmpty()) {
                s.add(temp.pop());
            }
            return num;
        }
    }

    // Function to remove an element from top of the stack2.

    public int pop2() {
        // code here
        if (s1End == s.size() - 1) {
            return -1;
        } else {
            return s.pop();
        }
    }
}
