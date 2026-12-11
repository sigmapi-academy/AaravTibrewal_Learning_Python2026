package NestedLoops;
import java.util.*;


/**
 * Write a description of class Q1j here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
/**
 * 	
 * 	1 2 3 4 5
	  2 3 4 5
	    3 4 5
	      4 5
	        5
 */
public class Q1j
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N, i, j;
        System.out.print("\fEnter number of lines (3<= N < 10): ");
        N = sc.nextInt();
        if( N >= 3 && N < 10){
            i = 0;
            while(i < N){
                j = 0;
                //loop for space
                while(j < i){
                    System.out.print("  ");
                    j++; // j = j + 1;
                }
                // loop to print digits
                j = i + 1;
                while(j <= N){
                    System.out.print(j+" ");
                    j++;
                }
                i = i + 1;
                System.out.print("\n"); //send the cursor to next line
            }
        }
        else{
            System.out.print("\nInvalid input");
        }
    }
}