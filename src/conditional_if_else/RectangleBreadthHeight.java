package conditional_if_else;

import java.util.Scanner;
//given lenght and breadth of arectangle WAP to find weather the area of rectangle is greater than it perimeter

public class RectangleBreadthHeight {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the lenght :");
        int length =sc.nextInt();

        System.out.println("Enter the breadth :");
        int breadth =sc.nextInt();

        int area=breadth+length ;
        System.out.println("the area of rectangle is :" +area);

        int perimeter= 2*(length +breadth);
        System.out.println("the perimeter is ;" +perimeter );

        if(area> perimeter){
            System.out.println("the area is greater ");
        }
        else{
            System.out.println("the area is not greater ");

        }

    }
}
