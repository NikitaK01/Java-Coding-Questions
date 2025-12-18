public class CustomStack {
    private static final int defaultSize = 10;

    private int top;
    private int[] stack;

    public CustomStack(){
        this.top = -1;
        this.stack = new int[defaultSize];
    }

    private boolean isFull(){
        if(top == defaultSize-1){
            return true;
        }
        return false;
    }

    private boolean isEmpty(){
        return top == -1 ? true : false;
    }

    public void push(int n){
        if(isFull()){
            System.out.println("Stack is full");
            return;
        }
        stack[++top] = n;
    }

    public void pop(){
        if(isEmpty()){
            System.out.println("Stack is empty !");
            return;
        }
        top--;
    }

    public void peek(){
        if(isEmpty()){
            System.out.println("Stack is empty !");
            return;
        }
        System.out.println(stack[top]);
    }
}
