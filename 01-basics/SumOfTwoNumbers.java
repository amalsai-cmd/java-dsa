import java.util.Scanner;

public class SumOfTwoNumbers{
    public static void main(String[] args){
        int a,b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value:");
        a=sc.nextInt();
       
       System.out.println("Enter b value :");
       b = sc.nextInt();
       System.out.println(a+b);
 sc.close();
    }
}