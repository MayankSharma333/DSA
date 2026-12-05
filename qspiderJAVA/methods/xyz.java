package qspiderJAVA.methods;

public class xyz {

    int x=30;
    static int y=20;
    public static void main(String[] args) {
       xyz t1=new xyz();
       t1.x=88;
       t1.y=99;
       int z= t1.x+t1.y;
       xyz t2=new xyz();

        System.out.println(t2.x+":"+t2.y+":"+z);
    }
}
