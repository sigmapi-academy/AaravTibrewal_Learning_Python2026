package Methods;
import java.util.*;


/**
 * Write a description of class FactorialOfEachDigit here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FactorialOfEachDigit
{
    public void printFactorial(int x){
        /**
         * For example:
         * x = 5
         * this method will print
         * 5 * 4 * 3 * 2 * 1
         */
        //Write your code here
    }
    public int factorial(int x){
        //write youe code here and change the return statement
        return 0;
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N, d, f;
        System.out.print("\fEnter any number: ");
        N = sc.nextInt();
        FactorialOfEachDigit fob = new FactorialOfEachDigit();
        while(N > 0){
            d = N % 10;
            f = fob.factorial(d);//calling factorial function to calculate factorial
            System.out.print("\nFactorial of " + d + " = ");
            fob.printFactorial(d); //calling printfactorial function to print all the values
            System.out.print(" = " + f);
            N = N/10;
        }
    }
}