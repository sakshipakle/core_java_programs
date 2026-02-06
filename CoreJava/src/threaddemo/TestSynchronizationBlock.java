package threaddemo;

class Table1 {

    public void printTable(int n) {

        // synchronized block (critical section)
        synchronized (this) {
            for (int i = 1; i <= 5; i++) {
                System.out.println(n * i);
                try {
                    Thread.sleep(500);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }

        // non-synchronized code
        for (int j = 1; j <= 5; j++) {
            System.out.println("other calculation in printTable method");
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

class MyThread1 extends Thread {
    Table1 t;

    MyThread1(Table1 t) {
        this.t = t;
    }

    public void run() {
        t.printTable(5);
    }
}

class MyThread2 extends Thread {
    Table1 t;

    MyThread2(Table1 t) {
        this.t = t;
    }

    public void run() {
        t.printTable(100);
    }
}

public class TestSynchronizationBlock {

    public static void main(String[] args) {

        Table1 obj = new Table1();

        MyThread1 t11 = new MyThread1(obj);
        MyThread2 t12 = new MyThread2(obj);

        t11.start();
        t12.start();
    }
}
