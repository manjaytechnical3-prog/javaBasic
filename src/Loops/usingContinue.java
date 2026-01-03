package Loops;

import java.util.Scanner;
//  write a program to print number divisble by 2 up to 100 using continues ;

public class usingContinue {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();

        for (int i = 1; i <100; i++) {
            if(i==4 || i==20) continue; // continue means skip an itteration on a loop
            if(i%2==0)
            {
                System.out.println(i);
            }

        }
    }
}
