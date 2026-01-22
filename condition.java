import java.util.Scanner;
public class condition {
    public static void main(String[] args) {
      
        int month=45;
    String result = switch(month){
        case 1,3,5,6,8,12->"31 days";
        case 4,9->"30 days";
        case 2->"28/29 days";
        default->"Invalid month num";

    };
    System.out.println(result);
    }

    
}
