package Loops;

import java.util.Scanner;

// take a number from user and print n number . when user enterd the value
public class print_N_numberUser {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number you Want :");
        int n = sc.nextInt();
        for( int i=1; i<=n; i++){
            System.out.println(i);
        }


    }
}
