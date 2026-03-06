package WaysOfCreatingThread.ThreadClass.Ex02;

import WaysOfCreatingThread.ThreadClass.Ex01.MyThread;

public class DemoThread02 extends Thread {
    public void run(){
        for(int i=0;i<=5;i++){
            System.out.println("MyThread:" +i);
        }
    }
}
class Demo{
    static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
        for(int i =1;i<5;i++){
            System.out.println("Main Thread:" +i);
        }
    }
}
/*
start() creates new thread
run() contains logic
Output order is unpredictable
Both threads run independently
 */