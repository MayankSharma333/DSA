package qspiderJAVA.OOPS;

public class school {
    static student s = new student();   // static var
    student s2 = new student();          // instance var

    public static void main(String[] args) {

        System.out.println(s.roll);      // static is derctly access

        school t = new school();
        System.out.println(t.s2.roll);   // instance through object

        student s1 = new student();      // local var direct acess
         System.out.println(s1.roll);
        System.out.println(student.cid);
       s.m1();//method
       s.m2();// method-
    }
}