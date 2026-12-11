package MyArrays;
import java.util.*;


/**
 * Write a description of class AppToInsertOrDelete here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AppToInsertOrDelete
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int A[], size, ele, pos, ch;
        System.out.print("\fEnter number of elements: ");
        size = sc.nextInt();
        A = new int[size];
        while(true){
            System.out.print("\nPress 1 to insert element in the array A[]"
            + "\nPress 2 to delete an element from the array A[]"
            + "\nPress 3 to display the array A[]"
            + "\nPress 4 to insert element in order."
            + "\nPress 0 to exit."
            + "\nEnter your choice (0-4): ");
            ch = sc.nextInt();
            switch(ch){
                case 1:{
                    System.out.print("\nEnter integer value to insert: ");
                    ele = sc.nextInt();
                    System.out.print("\nEnter the index position to insert: ");
                    pos = sc.nextInt();
                    ArrayUtility.insertElement(A, ele, pos);
                    break;
                }
                case 2:{
                    System.out.print("\nEnter the index position to delete: ");
                    pos = sc.nextInt();
                    ArrayUtility.deleteElement(A, pos);
                    break;
                }
                case 3:{
                    ArrayUtility.printArray(A, "\nArray A[]");
                    break;
                }
                case 4:{
                    System.out.print("\nEnter any integer value: ");
                    ele = sc.nextInt();
                    ArrayUtility.insertElementInOrder(A, ele);
                    break;
                }
                case 0:{
                    System.out.print("\nThank you for using the memory space.");
                    return ; //exiting the main code                    
                }
                default:
                    System.out.print("\nWrong menu option selected.");
            }
        }
    }
}