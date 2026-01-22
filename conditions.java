import java.util.Scanner;
public class conditions {
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the month number: ");
        int month=sc.nextInt();
        String result=switch(month){
            case 1->"January";
            case 2->"February";
            case 3->"March";
            case 4->"April";
            case 5->"May";
            case 6->"June ";
            case 7->"July";
            case 8->"August";
            case 9->"September";
            case 10->"octomber";
            case 11->"November";
            case 12->"December";

            default->"Invalid choice";


        };

        System.out.println(result);

    }
    
}
