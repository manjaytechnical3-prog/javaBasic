package Function_Method;

public class passing_name {
    public static void main(String[] args) {
        String welcome= "simraungadh bara  nepal ";
        pass(welcome);   // we can name any thing

    }
    // the passing parameter we can changed any name
    // the value will passed over only the pass by value not refrence so we can change the different name ;
    static void pass(String name) {

        System.out.println(name);
    }
}
