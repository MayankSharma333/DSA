import java.util.Arrays;
public class variableArguments {
    public static void main(String[] args) {
        fun(2,3,4,5,67,78,99);
    }
    static void fun(int ...v){
        System.out.println(Arrays.toString(v));

    }

}
