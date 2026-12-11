package Chapter1.KeyboardInput;
import java.util.*;


/**
 * Write a description of class Q1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q1
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        double T, l, g;
        System.out.print("\fEnter the length of string attached with pendulam: ");
        l = sc.nextDouble();
        System.out.print("\nEnter the value of acceleration due to gravity: " );
        g = sc.nextDouble();
        T = 2 * (22.0/7)*Math.sqrt(l/g);
        System.out.print("\nT = " + T);
    }
}