public class perfectNumber {
    public static void main(String[] args) {
        int num=16;
        int org=num;

        int sum=0;
        for(int i=1;i<num;i++){
            if(num%i==0){

                sum+=i;
            }
        }
        if(org==sum){
            System.out.println("perfect number :"+org);
        }
        else{
            System.out.println("not perfect number :"+org);
        }
    }
}
