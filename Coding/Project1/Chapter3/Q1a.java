package Chapter3;


/**
 * Write a description of class Q1a here.
 * 1,4,9,16,
 * @author (your name)
 * @version (a version number or a date)
 */
public class Q1a
{
    public static void main(String args[]){
        System.out.print("\f");
        int times = 10, start = 1;
        while(start < times){
            System.out.print((start*start)+", ");
            start++;
        }
        System.out.print((start*start)+"\n");
    }
}