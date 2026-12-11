package Methods;
import java.util.*;


/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Calculator
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        float fx, fy, fr;
        String choice;
        System.out.print("\fWelcome to our calculator");
        //infinite loop
        ArithFun af = new ArithFun(); //object creation
        for(;;){
            System.out.print("\nPress +, -, *, /, %, ^");
            System.out.print("\nPress 'x' or 'X' to exit: ");
            choice = sc.next();
            sc.nextLine(); //to clear keyboard buffer.
            switch(choice){
                case "+":{
                    System.out.print("\nEnter first Number: ");
                    fx = sc.nextFloat();
                    System.out.print("\nEnter second Number: ");
                    fy = sc.nextFloat();
                    fr = af.add(fx, fy);
                    System.out.print("\nSum = " + fr);
                    break;
                }
                case "-":{
                    System.out.print("\nEnter first Number: ");
                    fx = sc.nextFloat();
                    System.out.print("\nEnter second Number: ");
                    fy = sc.nextFloat();
                    fr = af.sub(fx, fy);
                    System.out.print("\nDiff = " + fr);
                    break;
                }
                case "*":{
                    System.out.print("\nEnter first Number: ");
                    fx = sc.nextFloat();
                    System.out.print("\nEnter second Number: ");
                    fy = sc.nextFloat();
                    fr = af.mul(fx, fy);
                    System.out.print("\nProduct = " + fr);
                    break;
                }
                case "/":{
                    System.out.print("\nEnter first Number: ");
                    fx = sc.nextFloat();
                    System.out.print("\nEnter second Number: ");
                    fy = sc.nextFloat();
                    fr = af.div(fx, fy);
                    System.out.print("\nDivsion = " + fr);
                    break;
                }
                case "%":{
                    System.out.print("\nEnter first Number: ");
                    fx = sc.nextFloat();
                    System.out.print("\nEnter second Number: ");
                    fy = sc.nextFloat();
                    fr = af.mod((int)fx, (int)fy);
                    System.out.print("\nRemainder = " + fr);
                    break;
                }
                case "^":{
                    System.out.print("\nEnter first Number: ");
                    fx = sc.nextFloat();
                    System.out.print("\nEnter second Number: ");
                    fy = sc.nextFloat();
                    fr = af.exp(fx, fy);
                    System.out.print("\nExponetial value  = " + fr);
                    break;
                }
                case "x":
                case "X":{
                    System.out.print("\nThank you for using our calculator");
                    System.exit(0);
                }
                default:{
                    System.out.print("\nWrong option selected!!!");
                }
            }
        }
    }
}