package Function_Method;

import java.util.Scanner;

public class argumentPassing {
    public static void main(String[] args) {
//        int ans =sum2();
//        System.out.println(ans);
        int answer= sum3(10,20);
        System.out.println(answer);


    }
    static int sum3(int a, int b){
        int sum= a+b;
        return  sum;

    }


    static int sum2 (){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number 1:");
        int a= sc.nextInt();
        System.out.println("enter the number 2:");
        int b= sc.nextInt();
        int sum= a+b;
        return sum;

    }
}
