//Sum of digits

public class Sum_Digits {
    public static void main(String[] args) {
        int a=1234;
        int b=0;
        while(a!=0){
            b = a % 10;
            a=a/10;
            b=b+a;

        }
        System.out.println(b);
    }
}
