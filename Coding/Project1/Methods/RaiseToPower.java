package Methods;
import java.util.*;


/**
 * Write a description of class RaiseToPower here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RaiseToPower
{
    public int power(int x, int e){
        int p = 1;
        while(e >= 1){
            p = p * x;
            e--;
        }
        return p;
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N, d, p = 1, v;
        System.out.print("\fEnter any number: ");
        N = sc.nextInt();
        RaiseToPower rp = new RaiseToPower();
        while(N > 0){
            d = N % 10;
            v = rp.power(d, p);
            System.out.print("\n" + d + " ^ " + p + " = " + v);
            p++;
            N/= 10;
        }
    }
}