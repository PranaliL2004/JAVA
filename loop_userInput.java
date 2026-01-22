import java.util.*;

public class loop_userInput {
    public static void main(String []args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size for array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        // take values from user
        System.out.println("Enter values for array:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        // optional: print array to verify
        System.out.println("Array elements are:");
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
