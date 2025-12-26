import java.util.Scanner;
// WAP to take user input sum and find squar of it
public class userSquare {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("enter the number ");
        int a=sc.nextInt();
        int b =sc.nextInt();
        int square =(a+b)*(a+b);
        System.out.println("the square is :" + square);


    }
}
