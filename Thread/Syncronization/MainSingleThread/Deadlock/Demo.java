package Thread.Syncronization.MainSingleThread.Deadlock;

import com.sun.source.tree.SynchronizedTree;

public class Demo {
    public static void main(String[] args) {
        Object lock1 = new Object();
        Object lock2 = new Object();
        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("thread1 locked lock1");
            }
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
            synchronized (lock2) {
                System.out.println("Thread 1 is waiting for Lock2");
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2 locked lock2");
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                }
                synchronized (lock1) {
                    System.out.println("Thread 2 is waiting for Lock1");
                }
            }
        });
        t1.start();
        t2.start();
    }
}
