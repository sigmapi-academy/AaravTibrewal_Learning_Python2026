package Chapter2;
import java.util.*;


/**
 * Write a description of class CheckAge here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CheckAge
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int age;
        System.out.print("\fEnter your age: ");
        age = sc.nextInt();
        if (age <= 0){
            System.out.print("\nYou have entered invalid age.");
        }
        else if(age >= 18 && age <= 75){
            System.out.print("\nYou are eligible to learn driving.");
        }
        else if (age < 18){
            System.out.print("\nYou are under age.");
        }
        else{
            System.out.print("\nYou are over age.");
        }
    }
}