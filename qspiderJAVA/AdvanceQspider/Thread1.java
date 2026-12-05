package qspiderJAVA.AdvanceQspider;

public class Thread1 extends Thread{
 public void run(){
     System.out.println(Thread.currentThread().getName());
     for(int i=1;i<=5;i++){
         try{
             Thread.sleep(1000);
         }catch (InterruptedException e){
             e.printStackTrace();
         }
         System.out.println(i);
     }

 }
}
