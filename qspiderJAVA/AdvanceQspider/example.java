package qspiderJAVA.AdvanceQspider;

import java.io.IOException;



public class example {
    public static void main(String[] args) throws InterruptedException{
        Thread1 A = new Thread1();
        Thread1 B = new Thread1();
        A.start();
        A.setName("ThreadA");
        A.setPriority(1);
        A.join();
        System.out.println("Thread A complete");
        B.join();
        B.start();
        B.setName("ThreadB");
        B.setPriority(2);
    }
}
