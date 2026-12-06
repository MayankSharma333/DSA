
//Count digits

public class Count_digits {
    public static void main(String[] args) {
        int a=12345;
        int n=0;
        while(a!=0){
            a = a / 10;
            n++;

        }
        System.out.println(n);
    }
}
