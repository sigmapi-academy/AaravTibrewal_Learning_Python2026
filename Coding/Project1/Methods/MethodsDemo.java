package Methods;
import java.util.*;


/**
 * Write a description of class MethodsDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MethodsDemo
{
    public void draw(int howMany, char c){
        int i;
        for(i = 0; i < howMany; i++){
            System.out.print(c+" ");
        }
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int hm;
        char c;
        System.out.print("\fEnter number of characters to print: ");
        hm = sc.nextInt();
        System.out.print("Enter any character from keyboard: ");
        c = sc.next().charAt(0);
        
        MethodsDemo ob = new MethodsDemo();
        ob.draw(hm, c);
    }
}