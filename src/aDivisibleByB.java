import java.util.Scanner;
// take input
public class aDivisibleByB {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("enter the value of a:  ");
        int a=sc.nextInt();
        System.out.println("enter the value of b:  ");
        int b=sc.nextInt();
        int quotient= a/b;
        int reminder= a-(b*quotient);
        System.out.println("the reminder when  "+a+" is divisible  "+b+" and the reminder is " +reminder+"  ");

    }
}
