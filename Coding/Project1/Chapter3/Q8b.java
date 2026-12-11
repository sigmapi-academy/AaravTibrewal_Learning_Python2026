package Chapter3;

/**
 * Write a description of class Q8b here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q8b
{
    public static void main(String args[]){
        System.out.print("\f");
        double deno = 1, sum = 0;
        int start = 1;
        while(start < 20){
            sum += 1/deno;
            System.out.print("(1"+"/"+(int)deno +") + ") ;
            deno++;
            start++;
        }
        sum += 1/deno;
        System.out.print("(1"+"/"+(int)deno +") = " + sum) ;
    }
}