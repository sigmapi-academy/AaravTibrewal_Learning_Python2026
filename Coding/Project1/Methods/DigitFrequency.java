package Methods;
import java.util.*;


/**
 * Write a program to accept a number and display the frequency
 * of each digit present in the number. 
 * Sample Input: 341124 
 * Sample Output: 
 * The frequency of 1 = 2 
    The frequency of 2 = 1
    The frequency of 3 = 1  
    The frequency of 4 = 2
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DigitFrequency
{
    public static void main(String args[]){
        int N, freq, T;
        Scanner sc = new Scanner(System.in);
        System.out.print("\fEnter any number: ");
        N = sc.nextInt();
        
        T = 0;
        while( T < 10){
            freq = digitFrequency(N,T);
            if(freq > 0){
                System.out.print("\n The frequency of " + T + " = " + freq);    
            }
            T++;
        }
    }
    
    public static int digitFrequency(int N, int digit){
        int f = 0;
        while(N > 0){
            if(N%10 == digit){
                f++;
            }
            N /= 10; //chopping the last digit out.
        }
        return f;
    }
}