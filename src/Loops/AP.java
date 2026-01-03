package Loops;

import java.util.Scanner;

public class AP {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("enter the number ");
        int n=sc.nextInt();
// print ap 1,3,5,7,9..up to n ;

//        for(int i=1;i<=2*n-1; i+=2){   // this is not clean code
//            System.out.println(i);
//        }

//        //  print ap 1,3,5,7,9,...up to n;
//        int a=1, d=2;
//        for(int i=1;i<=n;i++){
//            System.out.println(a+"");    // this is clean code ;
//            a+=d;
//        }


//  print the ap - 4,7,10,13,16, upto n terms ;
        int a=4, d=3;
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");    // this is clean code ;
            a+=d;                        // loops are running n times ;
        }
    }
}
