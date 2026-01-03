package conditional_if_else.ElseIf;

import java.util.Scanner;

public class youngest_Age_three {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the manjay Ram Age :");
        int manjay =sc.nextInt();

        System.out.println("Enter the shyam Age :");
        int shyam = sc.nextInt();

        System.out.println("Enter the ajay  Age :");
        int ajay =sc.nextInt();

        if( manjay>shyam && manjay>ajay ){
            System.out.println( manjay+ "ages ram is youngest ");

        } else if (shyam>manjay && shyam>ajay ) {
            System.out.println(shyam+ " ages shyam is younget ");

        }
        else{
            System.out.println(ajay+ " ages ajay is youngest ");
        }

    }
}
