package conditional_if_else;

import java.util.Scanner;
// Take positive interger input and tell if is divisible by 5 or not
public class DivisibleBy_5 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the vlaue :");

        int n=sc.nextInt();
        if (n%5==0){
            System.out.println("the values is divisible by 5");
        }
        else{
            System.out.println("the values is not divisible by 5");

        }
    }
}
