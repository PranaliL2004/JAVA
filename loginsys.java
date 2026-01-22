import java.util.Scanner;
public class loginsys {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the username");
        String username= sc.nextLine();
       

        if (username.equals("admin")){
             System.out.println("Enter the password");
             String password= sc.nextLine();
            
             if(password.equals("admin@123")){
                System.out.println("Login successfully");

            }
            else{
                System.out.println("wrong password");
            }
        
        }
        else{
            System.out.println("Username not found");
        }

    }
    
}
