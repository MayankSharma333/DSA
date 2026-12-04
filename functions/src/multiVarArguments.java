import java.util.Arrays;
public class multiVarArguments {
    public static void main(String[] args) {
        multiVarArguments(3,4,"Mayank","Nitin","Harsh");

    }
    static void multiVarArguments(int a,int b,String...v){  // VARARGS varargs
        System.out.println(Arrays.toString(v));
        System.out.println("a: " + a);
        System.out.println("b: " + b);
    }
}
