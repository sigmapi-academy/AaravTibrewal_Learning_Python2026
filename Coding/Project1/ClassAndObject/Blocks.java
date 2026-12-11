package ClassAndObject;
import java.util.*;

/**
 * Write a description of class Blocks here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Blocks
{
    //instance variable block
    int x; 
    String y;
    static String school;
    //static block
    {
         school = "MPBHS";
         System.out.print("\nStatic block executed.");
    }
    
    void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter value of x: ");
        x = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the value of y in String: ");
        y = sc.nextLine();
    }
    
    void display(){
        System.out.println("\nx = " + x + "\ny = " + y +"\nschool = " + school);
    }
}