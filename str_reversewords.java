import java.util.*;
public class str_reversewords {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
          System.out.println("Enter one sentence: ");
        String str=sc.nextLine();
        String count[]=str.split(" ");
        String rev="";
        for(String word:count){
            for(int i=word.length()-1;i>=0;i--){
                rev+=word.charAt(i);
            }
            rev+=" ";
        }
        System.out.println("Reversed words:"+rev);
    }
}