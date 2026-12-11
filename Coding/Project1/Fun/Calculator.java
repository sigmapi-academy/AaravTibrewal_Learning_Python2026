package Fun;

import java.util.*;

public class Calculator {
    public static void printMenu(){
        System.out.println("Simple Calculator");
        System.out.println("1)Addition'+'");
        System.out.println("2)Subtraction'-'");
        System.out.println("3)Multiplication'*'");
        System.out.println("4)Division'/'");
        System.out.println("5)Power'^'");
        System.out.println("6)Percentage'%'");
        System.out.println("0)Exit");
        System.out.print("Choose operation (0-6):");

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double result;
        for(;;){
            printMenu();
            int choice = sc.nextInt();
            if(choice == 0){
                System.out.println("Thank you for using the calculator!");
                sc.close();
                return; //closing the main() method
            }
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice");
            }
            else{
                System.out.print("Enter the first number: ");
                double num1 = sc.nextDouble();
                System.out.print("Enter the second number: ");
                double num2 = sc.nextDouble();
                switch (choice) {
                    case 1:
                        result = num1 + num2;
                        System.out.println("Result: " + result);
                        break;
                    case 2:
                        result = num1 - num2;
                        System.out.println("Result: " + result);
                        break;
                    case 3:
                        result = num1 * num2;
                        System.out.println("Result: " + result);
                        break;
                    case 4:
                        result = num1 / num2;
                        System.out.println("Result: " + result);
                        break;
                    case 5:
                        result =  Math.pow(num1, num2);
                        System.out.println("Result: " + String.format("%.2f", result));
                        break;
                    case 6:
                        result = (num1 / (double)num2) * 100;
                        System.out.println("Result: " + String.format("%.2f", result)+ " %");
                        break;                    
                    default:
                        System.out.println("Invalid operation. Please select a valid operation.");
                        break;
                }
            }

        }
    }
}