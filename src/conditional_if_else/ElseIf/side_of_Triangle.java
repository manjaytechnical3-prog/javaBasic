package conditional_if_else.ElseIf;

import java.util.Scanner;

public class side_of_Triangle {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("enter the side of a :");
        int a =sc.nextInt();

        System.out.println("Enter the side of b :");
        int b=sc.nextInt();

        System.out.println("enter the side of c:");
        int c = sc.nextInt();

        if( a+b >c && b+c> a && a+c> b){
            System.out.println(" valid of the triangle :");

        }
        else{
            System.out.println("invalid the triangle :");
        }

    }
}
