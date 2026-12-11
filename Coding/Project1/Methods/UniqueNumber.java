package Methods;
import java.util.*;


/**
 * Write a description of class UniqueNumber here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class UniqueNumber
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int N;
        System.out.print("\fEnter any number: ");
        N = sc.nextInt();
        int i = 0;
        for(;i < 10; i++){
            if(countDigitInN(i, N) > 1){
                System.out.print("\nNot a unique number.");
                return ; //exit from main() to stop execution of the code.
            }
        }
        System.out.print("\nUnique number.");
    }
    
    public static int countDigitInN(int d, int Num){
        int count = 0;
        for(; Num > 0; Num = Num / 10){
            if(Num % 10 == d){
                count++;
            }
        }
        return count;
    }
}