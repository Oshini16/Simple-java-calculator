import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

         // Enter a first number
        System.out.print("Enter a first number: ");
        double num1 = sc.nextDouble();

        // Enter a operator
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        // Enter second number
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        // variable to store the calculation result
        double result;

        switch (operator){
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result= num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.print("Error! Because division by 0");
                    return; // Exit program
                }
                break;

            default:
                // Handle invalid operator input
                System.out.print(" Invalid operator ");
                return;

                }
                // Display the calculation result
                System.out.print("Result: " + result);

                sc.close();
        }
    }
