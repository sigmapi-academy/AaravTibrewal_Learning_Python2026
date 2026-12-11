package Chapter3;
import java.util.*;


/**
 * Description of class Q2 here.<br>
 * Program to input any N numbers(including positive and negative)<br>
 * Perform the following task.<br>
 * (a) Count and display the positive numbers<br>
 * (b) Count and display the negative numbers<br>
 * (c) Display the sum of positive numbers<br>
 * (d) Display the sum of negative numbers<br>
 * @author (Shiv)
 * @version (1.0 27/03/2024)
 */
public class Q2
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("\f");
        int N, sumOfPos = 0, sumOfNeg = 0, countOfPos = 0, countOfNeg = 0;
        int num;
        String pos = "", neg = "";
        System.out.print("Enter number of values to input: ");
        N = sc.nextInt();
        while(N > 0){
            System.out.print("Enter any integer value: ");
            num = sc.nextInt();
            if(num >= 0){
                countOfPos++;
                pos += num + " "; //concatenation(joining of values)
                sumOfPos += num; //sumOfPos = sumOfPos + num;
            }
            else{
                countOfNeg++;
                neg += num + " "; //concatenation(joining of values)
                sumOfNeg += num; //sumOfNeg = sumOfNeg + num;
            }
            N--;
        }
        System.out.print("\nOutput:");
        System.out.print("\nCount of positive numbers: "+ countOfPos);
        System.out.print("\n" + pos);
        System.out.print("\nCount of negative numbers: "+ countOfNeg);
        System.out.print("\n" + neg);
        System.out.print("\nSum of positive numbers: "+ sumOfPos);
        System.out.print("\nSum of negative numbers: "+ sumOfNeg);
    }
}