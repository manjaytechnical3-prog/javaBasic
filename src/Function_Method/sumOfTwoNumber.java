package Function_Method;

import java.util.Scanner;


public class sumOfTwoNumber {
    public static void main(String[] args) {

        int ans= sum2();
        System.out.println(ans);

    }

        static int sum2(){
            Scanner sc = new Scanner(System.in);
            System.out.println("enter the number1:");
            int num1 = sc.nextInt();
            System.out.println("enter the number2:");
            int num2 = sc.nextInt();
            int sum = num1 + num2;
            System.out.println("the sum is " +sum);
            return sum  ; // we return the value form sum methods

    }

    static void sum() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number1:");
        int num1 = sc.nextInt();
        System.out.println("enter the number2:");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        System.out.println("the sum is " +sum);
    }


}




        /*
        return_type name(){
           // body


        }return statement;

        */






