package NestedLoops;
import java.util.*;
import Methods.*;

/**
 * Write a description of class Pattern3 here.
 * Write a description of class Pattern2 here.
 * Write a description of class Pattern1 here.
 * WAP to input N and input a character
 * to print the following patterns.
 * Enter number of rows: 5
 * Enter character : #         
  # # # # # # # # # 
    # # # # # # #
      # # # # #
        # # #
          #
        # # #
      # # # # #
    # # # # # # #
  # # # # # # # # # 
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pattern3
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int i, rows;
        char c, space = ' ';
        System.out.print("\fEnter number of the upper and lower rows to print: ");
        rows = sc.nextInt();
        System.out.print("Enter any character from keyboard: ");
        c = sc.next().charAt(0);
        
        MethodsDemo ob = new MethodsDemo();
        
        for(i = 0; i < rows; i++){
            //print spaces 
            ob.draw(i+1, space);            
            //print characters
            ob.draw(((rows - i)*2-1), c);
            System.out.print("\n");
        }
        
        for(i = 1; i < rows; i++){
            //print spaces 
            ob.draw(rows-i, space);            
            //print characters
            ob.draw(i*2+1, c);
            System.out.print("\n");
        }
    }
}
