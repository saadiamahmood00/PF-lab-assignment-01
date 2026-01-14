/*write a program that takes 3 integer numbers from user say n1 n2 and n3 and prints all
 integer numbers from n1 to n2 with increment of n3 */
import java.util.Scanner;
 public class task3{
    public static void main(String[]agrs){
        Scanner read=new Scanner(System.in);
        System.out.println("enter your number 1");
        int n1=read.nextInt();
        System.out.println("enter your number 2");
        int n2=read.nextInt();
        System.out.println("enter your number 3");
        int n3=read.nextInt();
        while (n1<n2)
        {
            n1=n1+n3; 
        System.out.println(n1);
        }
    }
    
}
