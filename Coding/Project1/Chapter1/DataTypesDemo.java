package Chapter1;


/**
 * Write a description of class DataTypesDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DataTypesDemo
{
    public static void main(String args[]){
        boolean b = true;
        byte x = 10;
        short s = 3456;
        int i = 981212;
        long y = 123678123;
        float f = 1.314f;
        double d = 3.14;
        char c = 'Z';
        String name = "James Gosling";
        System.out.print("\f"); //clears the terminal window.
        System.out.print("\nb = " + b);
        System.out.print("\nx = " + x);
        System.out.print("\ns = " + s);
        System.out.print("\ni = " + i);
        System.out.print("\ny = " + y);
        System.out.print("\nf = " + f);
        System.out.print("\nd = " + d);
        System.out.print("\nc = " + c);
        System.out.print("\nFather of Java: " + name);
    }
}