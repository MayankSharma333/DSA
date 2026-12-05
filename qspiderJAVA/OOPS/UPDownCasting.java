package qspiderJAVA.OOPS;

public class UPDownCasting {
    public static void main(String[] args) {


        A a;  // parent reference

        // ----- Case 1: B ka object -----
        a = new B();   // Upcasting (Child -> Parent, implicit)

        if (a instanceof B) {
            B b1 = (B) a;   // Downcasting (Parent -> Child, explicit)
            b1.m2();        // ab B ka apna method call ho sakta hai
            System.out.println(b1.y);
        } else if (a instanceof C) {
            C c1 = (C) a;
            c1.m3();
            System.out.println(c1.r);
        }

        System.out.println("-----");

        // ----- Case 2: C ka object -----
        a = new C();   // Upcasting

        if (a instanceof B) {
            B b1 = (B) a;
            b1.m2();
            System.out.println(b1.y);
        } else if (a instanceof C) {
            C c1 = (C) a;   // Downcasting
            c1.m3();
            System.out.println(c1.r);
        }
    }


}

