import java.util.Scanner;
public class typecasting {
    public static void main(String args[]){
        int a=78;
        long b=90;

        long c=a;    //widening   --small to long
        int d=(int)b;   //narrowing  --large to small

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);

    }
    
}
