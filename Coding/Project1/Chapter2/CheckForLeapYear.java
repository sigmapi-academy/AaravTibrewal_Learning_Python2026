package Chapter2;
import java.util.*;


/**
 * Write a description of class CheckForLeapYear here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CheckForLeapYear
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int yyyy;
        System.out.print("\fEnter year(yyyy): ");
        yyyy = sc.nextInt();
        if(yyyy < 1000 || yyyy > 9999){
            System.out.print("\nInvalid year!");
        }
        else{
            if(yyyy % 100 == 0){
                if(yyyy % 400 == 0){
                    System.out.print("\nCentury year leap year.");
                }
                else{
                    System.out.print("\nCentury year but not a leap year.");
                }
            }
            else if (yyyy % 4 == 0){
                System.out.print("\nA leap year.");
            }
            else{
                System.out.print("\nNot a leap year.");
            }
        }
    }
}