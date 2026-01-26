package Function_Method;
/* in java shadowing of using the two variable with the same name within the scope
* that overload ;*/
public class shadowing {
    static int x =13; // this will be shadowed of line 8
    public static void main(String[] args) {
        System.out.println(x); // 13 print
        int x;  // the class variable at line 5 is shadowed by this ,
        x=23;
        System.out.println(x);

        sum();
        System.out.println();
    }
    static void sum(){
        System.out.println(x);


    }
}
