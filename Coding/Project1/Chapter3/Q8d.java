package Chapter3;


/**
 * Write a description of class Q8d here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q8d
{
    public static void main(String args[]){
        double start = 1;
        double sum = 0;
        System.out.print("\f");
        while(start < 19){
            sum += start/(start + 1);
            System.out.print((int)(start)+"/"+(int)(start + 1)+" + ");
            start++;
        }
        sum += start/(start + 1);
        System.out.print((int)start+"/"+(int)(start + 1)+" = "+sum);
    }
}