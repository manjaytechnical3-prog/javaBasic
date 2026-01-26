package Function_Method;

import java.util.Arrays;
import java.util.Scanner;

public class variableArgument {
    public static void main(String[] args) {

//        sum(20,13,33,33,40,50,60);
        multiple(44,45,"manjay " ,"sanjay kumar " , " prakash kumar ", " alok kumar ");

    }


    static void multiple(int a,int b,String ...m){
        System.out.println(Arrays.toString(m));

    }



    static void sum(int ...arry){
        System.out.println(Arrays.toString(arry));

//    } System.out.println(Arrays.toString(a));
}
}
