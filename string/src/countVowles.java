public class countVowles {
    public static void main(String[] args) {
        String str = "Hello World"; // Jis string mein count karna hai
        int count = 0; // Vowels store karne ke liye counter

        // Loop string ke har character par jayega
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i); // Current character uthaya

            // Check if character is a vowel
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
                    ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
                count++;
            }
        }
        System.out.println("Total Vowels: " + count);
    }
}