package conditional_if_else.ElseIf;

import java.util.Scanner;
// take 3 positive integer input and print the greatest of them (3 distinct);

public class GreatestAmongThreeInput {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number :");

        int a= sc.nextInt();
        int b= sc.nextInt();
        int c= sc.nextInt();

        if( a>b && a>c ){
            System.out.println("a is greatest : ");
        }
        else if(a<b && c<b){
            System.out.println("b is greatest ");

        }
        else if (c>a && c>b ){
            System.out.println("c is greatest :");

        }



    }
}
