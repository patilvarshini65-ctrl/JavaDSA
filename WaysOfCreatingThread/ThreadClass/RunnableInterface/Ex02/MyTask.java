package WaysOfCreatingThread.ThreadClass.RunnableInterface.Ex02;

public class MyTask implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i < 5; i++) {
            System.out.println("MyThread:" + i);
        }
    }
}

class Demo {
    static void main(String[] args) {
        MyTask obj1=new MyTask();

        Thread th1=new Thread(obj1);
//        Thread th2=new Thread(obj2);
        th1.start();

        for (int i = 1; i < 5; i++) {
            System.out.println("Child Thread:" + i);
        }

    }

}

