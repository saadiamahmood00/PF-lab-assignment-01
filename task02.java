/*wriite a program that takes input two integer number from 
the user and prints the values between them.*/ 
import java.util.Scanner;
public class task02 {
    public static void main(String[]agrs){
        Scanner read=new Scanner(System.in);
        System.out.println("enter your first number");
        int n1=read.nextInt();
        System.out.println("enter your second number");
        int n2=read.nextInt();
        while (n1<n2)
        {
            n1=n1+1;
            System.out.println(n1);
        }
    }
    
}
