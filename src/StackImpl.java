import java.util.Stack;

public class StackImpl {

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(40);
        stack.push(30);
        stack.push(50);

        System.out.println(stack.pop());

        CustomStack arr = new CustomStack();
        arr.pop();
        arr.peek();
        arr.push(10);
        arr.push(40);
        arr.push(100);
        arr.peek();
        arr.push(40);
        arr.pop();
        arr.peek();
        arr.push(90);
        arr.peek();
    }
}
