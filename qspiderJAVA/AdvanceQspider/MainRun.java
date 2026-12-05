package qspiderJAVA.AdvanceQspider;

public class MainRun {
    public static void main(String[] args) throws InterruptedException {
        Thread t=new Thread(new thread2());
        System.out.println(t.getState());
        t.start();
        System.out.println(t.getState());
        Thread.sleep(100);
        System.out.println(t.getState());
        t.join();
        System.out.println(t.getState());
    }
}
