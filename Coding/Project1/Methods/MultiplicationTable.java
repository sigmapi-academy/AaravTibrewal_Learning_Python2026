package Methods;
import java.util.Scanner;

/**
 * Write a description of class MultiplcationTable here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MultiplicationTable
{
    public void printMultiplicationTable(int X, int N){
        int P, M = 1;
        System.out.print("\nMultipication table of "+X+
            " up to "+N+" terms.");
        for(; M <= N; M++){
            P = X * M;
            System.out.print("\n"+X+" * " + M + " = " + P);
        }
    }

    public static void main(String args[]){
        int X, Y, N;
        Scanner sc = new Scanner(System.in);
        //input lower bound, upper bound and number of terms
        System.out.print("\fEnter LOWER BOUND: ");
        X = sc.nextInt();
        System.out.print("Enter UPPER BOUND: ");
        Y = sc.nextInt();
        System.out.print("Enter number of terms: ");
        N = sc.nextInt();
        MultiplicationTable mt = new MultiplicationTable();
        for(;X <= Y; X++){
            mt.printMultiplicationTable(X, N);
        }
    }
}