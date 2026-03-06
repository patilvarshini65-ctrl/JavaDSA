package WaysOfCreatingThread.ThreadClass.Ex01;

public class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running");
    }
}
class Demo {
    static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start(); //we have to mention start() instead of run(); because went the thread to both run and
    }
}

