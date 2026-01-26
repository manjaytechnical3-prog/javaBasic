package Function_Method;

import java.util.Scanner;

public class swapValue {
    public static void main(String[] args) {
        /* we swap the integer value taking input form user and swap the value */
//        int a=10;
//        int b=20;
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the value of a:"); // taking user input and swap the value
        int a= sc.nextInt();
        System.out.println("enter the value of b: ");// taking the input of b from the user
        int b= sc.nextInt();


// swap the value of a and b ;
        int temp=a; // we make temp variable assign the value of a that set '
        a=b;    // we assign the value  a=b ;
        b=temp; // then the value of temp assign  to b , and b print the temp value
        System.out.println("the value of a : " + a + ", the value of b : " +b);




    }
}
