package NestedLoops;
import java.util.*;


/**
 * Write a description of class Pattern1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pattern1
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("\f");
        int i, j, L;
        
        System.out.print("Enter number of lines (2 < lines < 10): ");
        L = sc.nextInt();
        if(L > 2 && L < 10){
            for(i = 0; i < L; i++){
                //loop for spacing
                for(j = 0; j < L - i - 1; j++){
                    System.out.print("  ");
                }
                //loop to print numerals
                for(j = 0; j <= i; j++){
                    System.out.print((j+1)+" ");
                }
                System.out.print("\n"); //move the cursor to next line
            }
        }
        else{
            System.out.print("\nInvalid input!!!");
        }
    }
}