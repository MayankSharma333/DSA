public class returnString {
    public static void main(String[] args) {
        String message=greet();     // Calling the greet() method and storing the returned string in 'message'
        System.out.println(message);  //Printing the returned string
    }
    static String greet(){  // Method that returns a string
        String greeting=" hey!! how are you ";  // Defining a string variable
        return greeting;   // Returning the string value to the caller
    }
}
