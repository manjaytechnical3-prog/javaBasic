package conditional_if_else.Nested_if_else;

import java.util.Scanner;

// we learn How nested if else is working . the if statement inside the another if statement is called
// nested if else. how does it work
public class Nested_overview {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter the number :");
        int n = sc.nextInt();

        if(n%5==0){
            if(n%3==0){
                System.out.println("it is divisible by 3 and 5 :");

            }


        } else {
            System.out.println("not divisible ");

        }
    }
}
