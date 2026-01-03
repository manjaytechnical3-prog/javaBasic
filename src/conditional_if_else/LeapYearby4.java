package conditional_if_else;

import java.util.Scanner;
// Any years is input through the keyboard .WAP to detemine wheather the year is leap year or not
//(considering learp year coccurs after every 4 years )

public class LeapYearby4 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter the Years :");
        int n= sc.nextInt();
        if(n%4==0){
            System.out.println("the entered year is leap Year :");

        }
        else{
            System.out.println("the entered Year is not leap Year ");
            System.out.println("thank U ");

        }
    }
}
