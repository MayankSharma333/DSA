//Sum of digits

public class Sum_Digits {
    public static void main(String[] args) {
        int a=1234;
        int sum=0;
        while(a!=0){

           int b = a % 10;
            a=a/10;
           sum =sum+b;

        }
        System.out.println(sum);
    }
}
