import java.util.*;
public class loop1 {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size for array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        
        //take values from user
        System.out.println("Enter values for array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
            //enhanced / advanced for loop
            System.out.println("values from array:");
            for(int a:arr){
                System.out.println(a);

            }
        }
    }
    
}
