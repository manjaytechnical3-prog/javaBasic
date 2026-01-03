package Loops;

public class even1To100 {
    public static void main(String[] args) {

//        for(int i=2;i<=100;i=i+2){
//            System.out.println(i);
//        }

        // print even number
//        for(int i=1;i<=100;i++){
//            if(i%2==0) //if you remove 0 and add 1 then it will give odd number
//            {
//                System.out.println(i);
//            }
//        }

        //let's print 1 to 100 .which value is divisible by 3
        for (int i=1 ; i<=100;i++ ){
            if(i%3==0){
                System.out.println(i);
            }
        }
    }
}
