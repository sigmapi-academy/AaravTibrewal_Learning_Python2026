package Chapter3;
import java.util.*;


/**
 * Description of class Q5 here.
 * Display all the numbers between m and n input from the<br>
 * keyboard (where m < n, m > 0, n > 0), check and display the <br>
 * numbers that are perfect square. e.g. 25, 36, 49, ... are said to <br>
 * be perfect square number.<br>
 * [A number is said to be a perfect square if its square root is an integer number]
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q5
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("\f");
        int m, n, rt;
        System.out.print("Enter lower bound in m : ");
        m = sc.nextInt();
        System.out.print("Enter upper bound in n : ");
        n = sc.nextInt();
        if (m <= 0 || n <= 0){
            System.out.print("\nInvalid range!");
        }
        else if(m > n){
            System.out.print("\n (m < n) is not followed!");
        }
        else{
            while( m < n){
                rt = (int)Math.sqrt(m);
                if(rt*rt == m){
                    System.out.print(m+", ");
                }
                m++; //m is approaching n
            }
        }
    }
}