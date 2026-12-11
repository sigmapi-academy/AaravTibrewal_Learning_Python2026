package MyArrays;
import java.util.*;


/**
 * Write a description of class Application here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Application
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int A[], howMany;
        System.out.print("\fEnter number of elements: ");
        howMany = sc.nextInt();
        A = new int[howMany];
        
        //ArrayUtility.inputElements(A, "Enter values in array A[]: ", sc);
        ArrayUtility.inputRandomValues(A);
        ArrayUtility.printArray(A, "Values in A[] before sorting:");
        SortingAlgos.bubbleSort(A);
        ArrayUtility.printArray(A, "Values in A[] after sorting:");
    }
}