import StackPractice.*;

public class Main {
    public static void main(String[] args) {
        TwoStacksWithOne a = new TwoStacksWithOne();
        a.push2(4);
        a.push2(12);
        a.push1(8);

        System.out.println(a.pop2());
        System.out.println(a.pop2());
    }
}