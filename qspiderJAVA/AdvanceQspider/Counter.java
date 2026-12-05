package qspiderJAVA.AdvanceQspider;

public class Counter {
   int count;
    public int getcount() {
        return count;
    }
    public synchronized void inc(){
        count++;
    }

}
class ThreadCounter extends Thread{
    Counter counter;
    public ThreadCounter(Counter counter){
        this.counter=counter;
    }
    @Override
    public void run(){
        for(int i=1;i<=100;i++){
            counter.inc();
        }
    }
}