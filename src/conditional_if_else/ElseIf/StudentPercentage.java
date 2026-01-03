package conditional_if_else.ElseIf;

import java.util.Scanner;

// Take input percentage of a student and print the grade accoding to marks

public class StudentPercentage {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the percentage:");
        int n = sc.nextInt();

        if(n>90){
            System.out.println("excellent :");
        } else if (n>80) {
            System.out.println("Very Good :");

        } else if (n>70) {
            System.out.println("Good :");

        } else if (n>60) {
            System.out.println("Can do Better :");

        } else if (n>50) {
            System.out.println("Average students: ");


        } else if (n>40 ) {
            System.out.println("Below Average :");


        }
        if (n<40){
            System.out.println("fail Students :");

        }

    }
}
