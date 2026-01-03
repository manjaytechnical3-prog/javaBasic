package conditional_if_else.Nested_if_else;

import java.util.Scanner;

public class DivisibleBy5and3ButNot15 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter the number ");
        int n= sc.nextInt();

//        if(n%5==0 || n%3==0){
//            if(n%15!=0){
//                System.out.println("it is divisible by 3 and 5 but not 15  ");
//            }else {
//                System.out.println("not matching the condition ");
//            }
//        }
//        else{
//            System.out.println("not matching the condition ");
//        }
        if(n%15!=0 && (n%5==0 || n%3==0) ){
            System.out.println("this is divisible by 3 and 5 but not 15 ");
        }
        else {
            System.out.println("invalid not not matching ");
        }
    }
}
