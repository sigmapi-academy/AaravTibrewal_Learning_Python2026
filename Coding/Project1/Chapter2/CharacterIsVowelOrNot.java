package Chapter2;
import java.util.*;

/**
 * Write a description of class CharacterIsVowelOrNot here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CharacterIsVowelOrNot
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        char x;
        System.out.print("\fEnter any alphabet: ");
        x = sc.next().charAt(0); //this is how we take input in char variable.
        if ((x >= 'A' && x <= 'Z')|| (x >= 'a' && x <= 'z')){
            switch(x){
                case 'a': case 'e':case 'i':case 'o':case 'u':
                case 'A': case 'E':case 'I':case 'O':case 'U':
                    System.out.print("\nVowel");
                    break;
                default:
                    System.out.print("\nConsonant");
            }
        }
        else{
            System.out.print("\nEntered character is not an alphabet.");
        }
    }
}