package advanced.concurrency;

/*
public class RunnableThreadDemo extends  Thread{
    public void run(){
        System.out.println("this code is inside of thread");
    }
    public static void main(String[] args) {
           RunnableThreadDemo th = new RunnableThreadDemo();
           th.start();
        System.out.println("This code is outside of thread");
    }

}
*/
public class RunnableThreadDemo implements Runnable{
    public void run(){
        System.out.println("this code is inside of thread");
    }
    public static void main(String[] args) {
        RunnableThreadDemo th = new RunnableThreadDemo();
       Thread obj = new Thread(th);
       obj.start();
    }
}