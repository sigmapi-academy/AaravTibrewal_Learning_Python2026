package Chapter3;


/**
 * Write a description of class Q8c here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q8c
{
    public static void main(String args[]){
        int start = 1;
        double sum = 0;
        System.out.print("\f");
        while(start < 18){
            sum += 1.0/start;
            System.out.print("1/"+start+" + ");
            start += 2;
        }
        sum += 1/start;
        System.out.print("1/"+start+" = "+sum);
    }
}