package conditional_if_else;

import java.util.Scanner;
// Take integer input and print the absolute value of that integer ;

public class AbsoluteValues {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the value :");
        int n= sc.nextInt();

        if(n<0){
            n=n*(-1); // n is less that 0 obvisouly it give negative value.
                       // If negative multiply by negative value it gives positive values;

        }
        System.out.println("the absoulute value is : " +n);
    }
}
