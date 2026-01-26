package Function_Method;

import java.util.Arrays;

public class ChangeValue {
    public static void main(String[] args) {

        int arr[]={ 1,10,22,30,79,23,39};
        change(arr); // passed the value of arr and change
        System.out.println(Arrays.toString(arr));

    }
    static void change(int[]numb){// simple passing the int parameter of the main method ;
        numb[0]=99; // the value go in main method of int arr and changes the index of 0 value put over there 99 ;

    }



}
