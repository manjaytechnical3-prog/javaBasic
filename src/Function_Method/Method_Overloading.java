package Function_Method;

public class Method_Overloading {
    public static void main(String[] args) {
//        fun("manjay");
        fun(89);
    }
    static int fun (int a){// Here same name but different parameter
        System.out.println( a);
//        System.out.println(b);
        return a  ;


    }
    static void fun( String name){
        System.out.println(name);
    }
}
