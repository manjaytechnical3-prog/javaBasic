package conditional_if_else;

import java.util.Scanner;

public class profit_loss {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter the value of cp and sp ");

        int cp= sc.nextInt();
        int sp= sc.nextInt();
        if(cp>sp){
            cp= cp-sp;
            System.out.println("loss by :"+cp);

        }
        if(cp<sp){
            sp=sp-cp;
            System.out.println("profit by :"+sp);


        }

    }
}
