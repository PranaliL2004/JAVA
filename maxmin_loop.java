import java.util.*;
public class maxmin_loop {

     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int arr[]=new int[n];

        System.out.println("Enter the numbers:");
        for(int i=0;i<=n;i++){
            arr[i]=sc.nextInt();


        }
      int max = arr[0];

        // Advanced for loop
        for(int x : arr){
            if(x > max){
                max = x;
            }
        }
        System.out.println("Max : " + max);

     }
}