package threaddemo;

class Customer {
    int amount = 10000;

    synchronized void withdraw(int withdrawAmount) {
        System.out.println("Going to withdraw...");

        if (this.amount < withdrawAmount) {
            System.out.println("Less balance, waiting for deposit...");
            try {
                wait(); // waiting for deposit
            } catch (Exception e) {
                System.out.println(e);
            }
        }

        this.amount -= withdrawAmount;
        System.out.println("Withdraw completed. Remaining balance: " + amount);
    }

    synchronized void deposit(int depositAmount) {
        System.out.println("Going to deposit...");
        this.amount += depositAmount;
        System.out.println("Deposit completed. Balance: " + amount);

        notify(); // notify waiting thread
    }
}

public class DemoInterCommunication {

    public static void main(String[] args) {

        final Customer c = new Customer();

        // Withdraw Thread
        new Thread() {
            public void run() {
                c.withdraw(15000);
            }
        }.start();

        // Deposit Thread
        new Thread() {
            public void run() {
                c.deposit(10000);
            }
        }.start();
    }
}
