package conditional_if_else.ElseIf;

import java.util.Scanner;
// Q1: take positive integer input and tell if it is divisible by 5 and 3 ;
// Q2: take positive integer input and tell if it is divisible by 5 but not divisible by 3 ;

public class DivisibleBy5and3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the Number :");
        int n=sc.nextInt();

        if(n%5==0 && n%3==0){
            System.out.println("It is divisible by 5 and 3 :");

        }else {
            System.out.println("It is not divisible by 5 and 3 :");

        }
    }
}
