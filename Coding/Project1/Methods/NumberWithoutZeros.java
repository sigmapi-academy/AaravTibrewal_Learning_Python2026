package Methods;
import java.util.*;


/**
 * Write a description of class DuckNumber here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NumberWithoutZeros
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N;
        System.out.print("\fEnter any integer value: ");
        N = sc.nextInt();
        int i = 0, newNum = 0, rem;
        while(N > 0){
            rem = N % 10;
            if( rem > 0){
                newNum = newNum + rem * (int)Math.pow(10, i);
                i++;
            }
            N = N / 10; //chopping out the digit.
        }
        System.out.print("\nNumber after removing zero's : " + newNum);
    }
}