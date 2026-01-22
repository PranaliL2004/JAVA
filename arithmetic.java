import java.util.Scanner;
public class arithmetic {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter 2 num: ");
        int a=sc.nextInt();
        int b=sc.nextInt();

        System.out.println("-----------Calculator ");
        System.out.println("1.Addition ");
        System.out.println("2.Substraction ");
        System.out.println("3. Division ");
        System.out.println("4.Multiplication ");
        System.out.println("Enter your choice : ");
        int choice=sc.nextInt();

        switch(choice){
            case 1 ->System.out.println("Addition :" + (a + b));
            case 2 ->System.out.println("Substraction :" + (a - b));
            case 3  ->{
                if (b == 0){
                    System.out.println("Error: Cannot divide by 0");
                }else{
                    double result= (double) a/b;
                    System.out.println("Division :" + result);
                }
            }
            
            case 4  ->System.out.println("Multiplication :" + (a * b));
            default -> System.out.println("Invalid choice" );
        }
        
    }
    
}
