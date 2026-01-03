package conditional_if_else.ElseIf;

import java.util.Scanner;

public class TwodigitNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the Number :");

        int n= sc.nextInt();

        if(n>9 && n<100){
            System.out.println("this is the 2 digit number :");

        }
        else {
            System.out.println("this is not a 2 digit number :");

        }
    }
}
