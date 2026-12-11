package MyArrays;
import java.util.*;

/**
 * Write a description of class MaxAndMinTemperature here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MaxAndMinTemperature
{
    public static void main(String args[]){
        System.out.print("\f");
        Scanner sc = new Scanner(System.in);
        int daysInMonth [] = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        String monthName [] = {"", "January", "February", "March", "April", "May",
                "June", "July", "August", "September", "October", "November",
                "December"};
        System.out.print("Enter month number to store the temperature: ");
        int monthNumber = sc.nextInt();
        if (monthNumber < 1 || monthNumber > 12){
            System.out.print("\nInvalid month number.");
            System.exit(monthNumber);
        }
        
        Random r = new Random();
        double temp[] = new double[daysInMonth[monthNumber]];
        int i;
        System.out.print("\nEnter temperature of month: " + monthName[monthNumber]+"\n");
        for(i = 0; i < temp.length; i++){
            //System.out.print("Enter temperature for "+ (i+1) + monthName[monthNumber] 
                //+ ": "); 
            //temp[i] = sc.nextDouble();
            temp[i] = r.nextDouble(0, 50);
        }
        //finiding maximum and minimum temperature
        int maxTDay = 0, minTDay = 0;
        for(i = 1; i < temp.length; i++){
            if(temp[maxTDay] < temp[i]){
                maxTDay = i; //storing the maximum temperature day index.
            }
            if(temp[minTDay] > temp[i]){
                minTDay = i; //storing the minimum temperature day index.
            }
        }
        
        System.out.print("\nMaximum temperature on " + (maxTDay+1) + " " + 
        monthName[monthNumber] + " is " + String.format("%.2f", temp[maxTDay]));
        
        System.out.print("\nMinimum temperature on " + (minTDay + 1) + " " + 
        monthName[monthNumber] + " is " + String.format("%.2f", temp[minTDay]));
        
        System.out.print("\nTemperatures in " + monthName[monthNumber] + "\n[");
        for(i = 0; i < temp.length - 1; i++){
            if(i % 10 == 0){
                System.out.print("\n");
            }
            System.out.print(String.format("%.2f", temp[i])+", ");
        }
        System.out.print(String.format("%.2f", temp[i]) + "\n]\n");
    }
}