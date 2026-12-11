package Chapter3;

/**
 * Write a description of class Q8e here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q8e
{
    public static void main(String args[]){
        int t = 2, sum = 0, sign = 1;
        System.out.print("\f");
        while (t < 20){
            sum += (t * sign);
            if(t*sign < 0){
                System.out.print((t*sign)+"+");
            }
            else{
                System.out.print((t*sign));
            }
            t += 2;
            sign *= -1; //toggling the sign
        }
        sum += (t * sign);
        System.out.print((t*sign) + " = " + sum);
    }
}