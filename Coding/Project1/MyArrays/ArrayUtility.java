package MyArrays;
import java.util.*;


/**
 * Write a description of class ArrayUtility here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayUtility{
    //class variable: it can be accessible outside the class by using class reference.
    static int filled = -1;  
    /**
     * In this method ele will be inserted at its appropriate position in the 
     * array A[].
     * This method always works on ordered array(Ascending order),
     * otherwise use insertElement(int A[], int ele, int position)
     * @param ele Element to insert in array A[]
     * @param A[] Integer Array
     */
    public static void insertElementInOrder(int A[], int ele){
        if(filled == A.length -1){
            System.err.print("\nArray is full");
            return; //exit the function
        }
        int i;
        for(i = filled; i >= 0 && A[i] > ele; i--){
            A[i + 1] = A[i];
        }
        A[i + 1] = ele;
        filled++;
    }
    
    public static void insertElement(int A[], int ele, int position){
        //1. position must be valid index of the array.
        if (position < 0 || position >= A.length){
            System.err.print("\nINVALID POSITION!");
            return; //code will not continue.
        }
        //2. There must be space to fit the element by shifting other elements.
        if(filled == A.length - 1){
            System.err.print("\nArray is full, insertion is not possible");
            return; //code will not continue.
        }
        
        int i;
        for(i = filled; i >= position; i--){
            A[i + 1] = A[i]; //shifting the current elements to the next position.
        }
        A[i+1] = ele; // i + 1 is the vacant space.
        filled++;
    }
    
    public static void deleteElement(int A[], int position){
        //1. position must be valid index of the array.
        if (position < 0 || position >= A.length){
            System.err.print("\nINVALID POSITION!");
            return; //code will not continue.
        }
        
        //write down the code to delete an element.
    }
    public static void inputElements(int A[], String msg, Scanner sc){
        System.out.print("\n" + msg + "\n");
        int i;
        for(i = 0; i < A.length; i++){
            System.out.print("["+i+"]: ");
            A[i] = sc.nextInt();
        }
    }
    
    public static void inputRandomValues(int A[]){
        Random r = new Random();
        int i;
        for(i = 0; i < A.length; i++){
            A[i] = r.nextInt(10, 1000);
        }
    }
    
    public static void printArray(int A[], String msg){
        if(filled == -1){
            System.err.print("\nEmpty Array");
            return; //exit from the method.
        }
        System.out.print("\n" + msg + "\n[");
        int i;
        for(i = 0; i < filled; i++){
            System.out.print(A[i]+", ");
        }
        System.out.print(A[i] + "]\n");
    }
}