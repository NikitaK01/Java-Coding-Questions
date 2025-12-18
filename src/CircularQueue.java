public class CircularQueue {
    private int[] queue;
    private int end = 0;
    private int front = 0;
    private int size = 0;

    public CircularQueue(){
        this.queue = new int[5];
    }

    public void display(){
        for(int x: queue){
            System.out.print(x+ "    ");
        }
        System.out.println("END");
    }

    public void insert(int n){
        if(isFull()){
            System.out.println("Queue is full");
            return;
        }
        queue[end++] = n;
        end = end % queue.length;
        size++;
    }

    public void remove(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        front++;
        front = front % queue.length;
        size--;
    }

    private boolean isFull(){
        return size == queue.length-1;
    }

    private boolean isEmpty(){
        return size == 0;
    }

    public static void main(String[] args) {
        CircularQueue x = new CircularQueue();
        x.remove();
        x.insert(3);
        x.insert(5);
        x.insert(7);
        x.insert(6);
        x.insert(2);
        x.insert(34);
        x.display();
        x.remove();
        x.display();
        x.remove();
        x.display();
        x.insert(45);
        x.display();
    }
}
