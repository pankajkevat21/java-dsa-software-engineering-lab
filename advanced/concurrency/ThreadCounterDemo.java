package advanced.concurrency;

public class ThreadCounterDemo  extends Thread{
    static int amount = 0;
    public static void main(String[] args) {
        ThreadCounterDemo cn = new ThreadCounterDemo();
        cn.start();
        while (cn.isAlive())
        {
            System.out.println("Waiting");
        }
        System.out.println("Main:"+amount);
        amount++;
        System.out.println("Main:"+amount);


    }
    public void run(){
        amount++;
    }
}
