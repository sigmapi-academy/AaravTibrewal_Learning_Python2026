package Chapter3;

/**
 * Write a description of class Q8a here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q8a
{
    public static void main(String args[]){
        System.out.print("\f");
        int start = 1, sum = 0, sqr;
        while(start < 20){
            sqr = start*start;
            sum = sum + sqr;
            System.out.print(sqr + " + ");
            start++;
        }
        sqr = start*start;
        sum = sum + sqr;
        System.out.print(sqr + " = "+sum);
    }
}