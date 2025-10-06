import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //  Take First input
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
		
		// Take Second Input
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        // Choose one option from the below option
        System.out.print("Choose operation (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        double result = 0;

        // Perform calculation using switch
        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Error: Division by zero is not allowed!");
                    sc.close();
                    return; // exit program
                }
                break;
            default:
                System.out.println("Invalid operator!");
                sc.close();
                return;
        }

        // Print result
        System.out.println("Result: " + result);

        sc.close();
    }
}
