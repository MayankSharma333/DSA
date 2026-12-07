public class HCF {
    public static void main(String[] args) {
        int num1=12;
        int num2=16;
        int hcf=0;
        int i=1;
        while(i<=num1){
            if(num1%i==0 && num2%i==0){
                hcf=i;
            }
            i++;
        }
        System.out.println(hcf);
    }
}
