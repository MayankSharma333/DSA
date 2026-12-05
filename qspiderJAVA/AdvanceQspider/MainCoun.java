package qspiderJAVA.AdvanceQspider;

public class MainCoun {
    public static void main(String[] args) throws InterruptedException {
        Counter c=new Counter();
       ThreadCounter t1=new ThreadCounter(c);
       t1.start();
        ThreadCounter t2=new ThreadCounter(c);
        t2.start();
        t1.join();
        t2.join();
        System.out.println(c.getcount());
    }
}
