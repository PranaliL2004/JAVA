import java.util.*;
public class str_reverseword {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
          System.out.println("Enter one sentence: ");
        String str=sc.nextLine();
        String rev=" ";
         String count[]=str.split(" ");
         System.out.println(Arrays.toString(count));

         for(int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
        }
       
        
        System.out.println("Count of words :"+count.length);
         System.out.println("Original string :" +str);
        System.out.println("Reversed string :" +rev);
    }
}         