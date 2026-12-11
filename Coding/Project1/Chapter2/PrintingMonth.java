package Chapter2;
import java.util.*;


/**
 * Write a description of class PrintingMonth here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PrintingMonth
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int monthNum;
        System.out.print("\fEnter any month number(1-12): ");
        monthNum = sc.nextInt();
        String monthName="";
        switch(monthNum){
            case 1:{
                monthName = "January";
                break;
            }
            case 2:{
                monthName = "February";
                break;
            }
            case 3:{
                monthName = "March";
                break;
            }
            case 4:{
                monthName = "April";
                break;
            }
            case 5:{
                monthName = "May";
                break;
            }
            case 6:{
                monthName = "June";
                break;
            }
            case 7:{
                monthName = "July";
                break;
            }
            case 8:{
                monthName = "August";
                break;
            }
            case 9:{
                monthName = "September";
                break;
            }
            case 10:{
                monthName = "October";
                break;
            }
            case 11:{
                monthName = "November";
                break;
            }
            case 12:{
                monthName = "December";
                break;
            }
            default: //it is also called dangling else statement.
                System.out.print("\nWrong month number entered by you!");
        }
        System.out.print("\n"+monthName);
    }
}