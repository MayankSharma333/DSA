public class shadowing {
    static int x =90; //x is a static variable and belongs to the shadowing class.

    public static void main(String[] args) {
        System.out.println(x);
        int x;
       // System.out.println(x);would cause a compilation error because Java does not allow accessing uninitialized local variables.
        x=40;
        System.out.println(x);
        fun(); //Inside fun(), there is no local x, so the global x is used.
    }
    static void fun() //Since fun() does not declare a local x, it refers to the global x (90).


    {
        System.out.println(x);
    }
}


 //Shadowing occurs when a local variable (inside a method or block) has the same name as a class-level (or global) variable.
//The local variable "shadows" or hides the global variable within its scope.