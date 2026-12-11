package MyArrays;
import java.util.Scanner;


/**
 * Write a description of class one here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class one
{
    public static void main(String args[]){
        Scanner Aarav = new Scanner(System.in);
        int A[] = new int[5];
        int i;
        System.out.print("\fEnter the values in A[]:\n");
        for(i = 0; i < A.length; i++){
            System.out.print("Enter value in A["+i+"]: ");
            A[i] = Aarav.nextInt();
        }
        
        System.out.print("\nArray A[]: \n[");
        for(i = 0; i < A.length - 1; i++){
            System.out.print(A[i] + ", ");
        }
        System.out.print(A[i]+"]\n");
    }
}