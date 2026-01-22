import java.util.*;
public class str_palindrone  {
    public static void main(String []args){
        String str="hello";
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
        }
        System.out.println("Original string :" +str);
        System.out.println("Reversed string :" +rev);

         if(str.equals(rev)){
            System.out.println("It is a Palindrome");
        } else {
            System.out.println("It is NOT a Palindrome");
        }
    }
    
}
