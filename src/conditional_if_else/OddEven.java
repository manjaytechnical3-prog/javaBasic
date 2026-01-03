package conditional_if_else;

import java.util.Scanner;
//Take positive integer input and tell if it is even of odd;
public class OddEven {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the value :");
        int n =sc.nextInt();

//if i write (n==0 ) means the n is equal to 0, and if (n=0) the value of n is 0
        if(n%2==0 ){
            System.out.println("the entered value is Even :");
            //code
        }
        if(n%2!=0){
            System.out.println("the entered value is Odd :");

        }

    }
}
