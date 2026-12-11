package Methods;
import java.util.*;

/**
 * Write a description of class PrimeAdamInteger here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PrimeAdamInteger
{
    public static boolean isPrime(int x){
        //code here
        int d, c ;
        for(c = 0,d = 1; d <= x; d++){
            if(x % d == 0){
                c++;
            }
        }
        if(c == 2){
            return true;
        }
        else{
            return false;
        }
    }

    public static int reverse(int x){
        int r = 0;
        //code here
        while(x > 0){
            r = r * 10 + x % 10;
            x = x/10;
        }
        
        return r;
    }

    public static void main(String args[]){
        int m, n;
        Scanner sc = new Scanner(System.in);
        System.out.print("\f m = ");
        m = sc.nextInt();   // Input lower bound in m
        System.out.print(" n = ");
        n = sc.nextInt(); // Input upper bound in n

        if (m >= n){
            System.out.print("\nINVALID INPUT.");
        }
        else{
            int count = 0;
            String output = "";
            while(m <= n){
                if (isPrime(m)){
                    int sqr1 = m * m;
                    int revm = reverse(m);
                    int sqr2 = revm * revm;
                    int revSqr2 = reverse(sqr2);
                    if(sqr1 == revSqr2){
                        count++;
                        output += m + " ";
                    }
                }
                m++;
            }
            System.out.print("\nTHE PRIME-ADAM INTEGERS ARE: ");
            if (count > 0){
                System.out.print("\n"+output);
            }
            else{
                System.out.print("\nNIL");
            }
            System.out.print("\nFREQUENCY OF PRIME-ADAM INTEGER IS: " + count);
        }
    }
}