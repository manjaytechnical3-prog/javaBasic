package conditional_if_else.ElseIf;

import java.util.Scanner;

public class threeDigitNumOrNot {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter the numbers :");
        int n= sc.nextInt();

        if(n>99 && n<1000){
            System.out.println("this is a three digit number :");

        }
        else {
            System.out.println("not valid number :");
        }
    }
}
