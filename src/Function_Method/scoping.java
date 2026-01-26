package Function_Method;

import org.w3c.dom.ls.LSOutput;

public class scoping {
    public static void main(String[] args) {
        // method scoping in detail
        int a=10;
        int b= 100;
//        System.out.println(num);// we canot use her because of method value canot use outside the body

    }
    static void moon(){
        int num=54;
        System.out.println(num);
//        System.out.println(a); // here we canot print the value main block in method
//        System.out.println(b);

    }
    // 2...BLOCK  Scope
    // we can only assign the value  inside the block not in outside the block
    {
        int a=100;
       int c=999;
        System.out.println(a);
    }
}
