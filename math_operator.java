import java.util.Scanner;

public class math_operator {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first number:");
    int a=sc.nextInt();
    System.out.println("Enter the second number:");
    int b=sc.nextInt();
    System.out.println("Enter the  number between 1 to 4 :");
    int ch=sc.nextInt();

    switch (ch) {
        case 1:
            System.out.println("Addition :" + (a + b));
            
            break;
             case 2:
            System.out.println("Substraction :" + (a-b));
            
            break;
             case 3:
            System.out.println("Multiplication :" + (a*b));
            
            break;
             case 4:
            System.out.println("Division :" + (a/b));
            
            break;
             case 5:
            System.out.println("Modulas :" + (a%b));
            
            break;
    
        default:
            break;
    }

    }
    
}
