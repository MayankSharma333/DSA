public class revPalindrom {
    public static void main(String[] args) {
        int num = 12321;
        int origanlNum = num;
        int rev = 0;

        while (num > 0) {
            int rem = num % 10;
            rev = rev * 10 + rem;
            num = num / 10;
        }
        System.out.println("revrse number: " + rev);
        if(origanlNum == rev){
            System.out.println("number is palidrom");
        }
        else {
            System.out.println("number is not palidrom");
        }
    }
}
