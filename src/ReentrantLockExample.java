import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample implements Runnable{

    private static ReentrantLock lock = new ReentrantLock();
    private Object l = new Object();
    private int number;

    public ReentrantLockExample(int number){
        this.number=number;
    }

    public int factorial(int n) throws InterruptedException {
//        synchronized (l) {
        lock.lock();
            try {
                if (n == 1 || n == 0) return 1;
                System.out.println("Accessing : " + Thread.currentThread());
                Thread.sleep(1000);
                return n * factorial(n - 1);
            } finally {
                System.out.println("Released : " + Thread.currentThread());
            lock.unlock();
            }
//        }
    }



    public static void main(String[] args) {
        Thread t1= new Thread(new ReentrantLockExample(3),"T-1");
        Thread t2= new Thread(new ReentrantLockExample(5),"T-2");
        Thread t3= new Thread(new ReentrantLockExample(6),"T-3");
        Thread t4= new Thread(new ReentrantLockExample(7),"T-4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }

    @Override
    public void run() {
        try {
            System.out.println("result : " +factorial(number));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
