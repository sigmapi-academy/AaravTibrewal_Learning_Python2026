package Chapter3;
import java.util.*;


/**
 * Write a description of class MultiplicationTable here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MultiplicationTable
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        double p, num;
        int times, count = 1;
        System.out.print("\fEnter any positive value: ");
        num = sc.nextDouble();
        System.out.print("Enter number of times you want (integer): ");
        times = sc.nextInt();
        while(count <= times){
            p = num * count;
            System.out.printf("\n%.2f * %d = %.2f",num,count,p);
            count++;
        }
        System.out.print("\nThis is the multiplcation table of "+ num);
    }
}