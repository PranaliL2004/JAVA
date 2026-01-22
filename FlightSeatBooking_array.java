import java.util.Scanner;
public class FlightSeatBooking_array {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        boolean flight[][]={new boolean[3],
                            new boolean[4],
                            new boolean[5]  };

        boolean flag=true;
        while (flag){

        //print the flight structure
        System.out.println("Welcome to flight seat booing");

        for(int i=0;i<flight.length;i++){
            
            System.out.print(i==0?"Business (1-"+flight[i].length+"):":(i==1?"Flight (1-"+flight[i].length+"):":"Economy(1-"+flight[i].length));

            for(int j=0;j<flight[i].length;j++){
                System.out.print(" ["+(flight[i][j]?"x":" ")+"]");
            }
            System.out.println();
        }

        //2.flight booking
        System.out.println("1.Business\n2.First\n3.Economy\n4.Exit");

        int row=sc.nextInt();
        if(row==4){
            System.out.println("Thank you");
            return;

        }
        if(row<1||row>4){
            System.out.println("Invalid row no.........");
            continue;
        }
        System.out.println("Enter a sear no between (1-"+flight [row-1].length+")");
        int col=sc.nextInt();

        flight[row-1][col-1]=true;

        System.out.println("Seat booked successfully");
    }
    }
}
