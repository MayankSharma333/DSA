public class palindrom {
    public static void main(String[] args) {
    }
    public boolean isPalindrome(String s) {
        char[] arr = s.toCharArray();
        int start=0;
        int end=arr.length-1;
        while(start < end){
            while(start < end && !Character.isLetterOrDigit(arr[start])){
                start++;
            }
            while(start < end && !Character.isLetterOrDigit(arr[end])){
                end--;
            }
            if(Character.toLowerCase(arr[start]) != Character.toLowerCase(arr[end])){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
