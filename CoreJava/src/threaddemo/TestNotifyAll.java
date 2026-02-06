package threaddemo;

class NotTest {

    synchronized void waitingMethod() {
        System.out.println(Thread.currentThread().getName() + " is waiting");
        try {
            wait(); // thread waiting
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(Thread.currentThread().getName() + " resumed");
    }

    synchronized void notifyMethod() {
        System.out.println("Notify All Method called");
        notifyAll(); // wake up all waiting threads
    }
}

class MyThreadDemo extends Thread {
    NotTest t;

    public MyThreadDemo(NotTest t) {
        this.t = t;
    }

    public void run() {
        t.waitingMethod();
    }
}

public class TestNotifyAll {

    public static void main(String[] args) throws InterruptedException {

        NotTest obj = new NotTest();

        MyThreadDemo t1 = new MyThreadDemo(obj);
        MyThreadDemo t2 = new MyThreadDemo(obj);

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t2.start();

        Thread.sleep(1000); // ensure threads are waiting

        obj.notifyMethod();
    }
}
