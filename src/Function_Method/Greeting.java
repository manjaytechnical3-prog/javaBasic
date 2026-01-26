package Function_Method;

import java.util.Scanner;

public class Greeting {
    public static void main(String[] args) {
//        greeting();
        Scanner in =new Scanner(System.in);
        System.out.println("enter your name :");
        String name=in.nextLine();


        String Personalised= myGreet(name);
        System.out.println(Personalised);

    }

     static String myGreet(String name) {
        String message = "hello " +name;
        return message;

    }

//    static void greeting(String name){
//        String message= "manjay kumar";
//        System.out.println(message);
//    }
}
