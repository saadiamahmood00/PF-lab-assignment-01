/*write a program that takes one integer number from the user and prints
 all the integers from 1 tto the user given number */
import java.util.Scanner;
public class task01{
    public static void main(String[]agrs){
        Scanner read=new Scanner(System.in);
        System.out.println("enter your number");
        int i=0;
        int n=read.nextInt();
        while (i<n)
        {
            i=i+1;
            System.out.println(i);
        }
    }
    
}
