package Chapter1;
import java.util.*;


/**
 * Write a description of class Q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q7
{
    public static void main(String args[]){
        int x, y, z, sm, m;
        Scanner sc = new Scanner(System.in);
        System.out.print("\fEnter 3 unequal numbers:");
        x = sc.nextInt();
        y = sc.nextInt();
        z = sc.nextInt();
        
        sm = x + y + z - Math.max(Math.max(x,y),z) - Math.min(Math.min(x,y),z);
        System.out.print("\nSecond minimum: " + sm);
    }
}