import org.w3c.dom.ls.LSOutput;

public class sameOccurence {
    public static void main(String[] args) {
        int arr[] = {1, 3, 3, 2, 3};
        int count = 0;
        int target = 3;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
            }

        }
        System.out.println(count);
    }

}