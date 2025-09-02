//Write a program to declare a volatile variable and explain its use in multithreading
class MyThread extends Thread {
    volatile boolean running = true;

    public void run() {
        System.out.println("Thread started...");
        while (running) {
            // Busy-waiting
        }
        System.out.println("Thread stopped!");
    }
}

public class twenty {
    public static void main(String[] args) throws InterruptedException {
        MyThread t = new MyThread();
        t.start();
        Thread.sleep(2000);
        System.out.println("Main thread changing running to false...");
        t.running = false;
    }
}