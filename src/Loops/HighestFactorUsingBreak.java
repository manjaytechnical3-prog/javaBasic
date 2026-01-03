package Loops;

import java.util.Scanner;
// find the highest factor of a number n (other than n itself )

public class HighestFactorUsingBreak {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number ");
        int n= sc.nextInt();

        int hf=1; // highest factor start from 1

//        for (int i = 1; i <n; i++) {    // loops run more
//            if(n%i==0){
//
//                hf=i;
//                break;
//
//            }
//
//        }
//        System.out.println(hf);

        for (int i =n-1; i>=1 ; i--) {

            if(n%i==0){
                hf=i;
                break;

            }

        }
        System.out.println(hf);
    }
}
