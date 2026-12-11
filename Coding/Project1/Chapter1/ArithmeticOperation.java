package Chapter1;
import java.util.*;


/**
 * Write a description of class ArithmeticOperation here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArithmeticOperation
{
    public static void main(String args[]){
        int a , b, r;
        Scanner sc = new Scanner(System.in);
        System.out.print("\fEnter first number: ");
        a = sc.nextInt();
        System.out.print("Enter second number: ");
        b = sc.nextInt();
        r = a + b;
        System.out.print("Sum = " + r);
    }
}