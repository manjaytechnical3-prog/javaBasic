package Loops;

import java.util.Scanner;
// WAP  to find the prime number or not ;

public class primeNumber {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the number :");

        int n= sc.nextInt();
        boolean flag= false; // means prime

        for(int i=2;i<n;i++){
            if(n%i==0){ // i is factor of n
                flag=true;  // means composite number
                break;
            }
        }
        if(flag == false){
            System.out.println("prime number :");
        }
        else{
            System.out.println("composite Number ");
        }
    }
}
