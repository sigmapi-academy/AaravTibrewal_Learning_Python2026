package Chapter2;
import java.util.*;


/**
 * Write a description of class SwitchStringExample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SwitchStringExample
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String level;
        int levelNum;
        System.out.print("\fEnter your level(Expert, Intermediate, Beginner): ");
        level = sc.next();
        switch(level){
            case "Beginner": case "beginner": levelNum = 1; break;
            case "Intermediate": case "intermediate":levelNum = 2; break;
            case "Expert": case "expert": levelNum = 3; break;
            default:
                levelNum = -1;
        }
        System.out.print("\nYour level is: " + levelNum);
    }
}