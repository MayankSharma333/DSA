public class exampleString {
    public static void main(String[] args) {
        String personalised=myGreet( "  mayank sharma");
        System.out.println(personalised);
    }
    static String myGreet(String name){
        String message="heyy!!! handsome \n"+name;
        return message;
    }
}
