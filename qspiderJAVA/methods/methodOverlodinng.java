package qspiderJAVA.methods;

public class methodOverlodinng {
    public static void main(String[] args) {
        methodOverlodinng a=new methodOverlodinng();
        a.m1();
        a.m1(8.9);
    }
    public static void m1(){
         int a=78;int b=10;
        System.out.println(a+b);
    }
    public static void m1(int x){
        int u=45;
        System.out.println(u+x);
    }

    public static void m1(double a){
        double u=99.34;
        System.out.println(u+a);
    }
    public static void m1(double i,int a){

    }
    public static void m1(int y,double r){

    }

}
