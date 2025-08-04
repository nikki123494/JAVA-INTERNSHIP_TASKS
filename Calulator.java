package INTERNSHIP;
import java.util.Scanner;
public class Calulator {
		   // Method for Addition
		    public static double add(double a, double b) {
		        return a + b;
		    }

		    // Method for Subtraction
		    public static double subtract(double a, double b) {
		        return a - b;
		    }

		    // Method for Multiplication
		    public static double multiply(double a, double b) {
		        return a * b;
		    }

		    // Method for Division
		    public static double divide(double a, double b) {
		        if (b == 0) {
		            System.out.println("Error: Cannot divide by zero.");
		            return 0;
		        }
		        return a / b;
		    }

		    public static void main(String[] args) {
		        Scanner scanner = new Scanner(System.in);
		        boolean condition = true;

		        while (condition) {
		            System.out.println("\n--- Calculator ---");
		            System.out.println("1. Add");
		            System.out.println("2. Subtract");
		            System.out.println("3. Multiply");
		            System.out.println("4. Divide");
		            System.out.println("5. Exit");
		            System.out.print("Choose an option (1-5): ");
		            int choice = scanner.nextInt();

		            if (choice == 5) {
		                condition = false;
		                System.out.println("Exiting calculator");
		                break;
		            }

		            System.out.print("Enter first number: ");
		            double num1 = scanner.nextDouble();

		            System.out.print("Enter second number: ");
		            double num2 = scanner.nextDouble();

		            switch (choice) {
		                case 1:
		                    System.out.println("Result for addition: " + add(num1, num2));
		                    break;
		                case 2:
		                    System.out.println("Result for subtraction: " + subtract(num1, num2));
		                    break;
		                case 3:
		                    System.out.println("Result for multiplication: " + multiply(num1, num2));
		                    break;
		                case 4:
		                    System.out.println("Result for division: " + divide(num1, num2));
		                    break;
		                default:
		                    System.out.println("Invalid option.");
		            }
		        }

		        scanner.close();
		    }
		}




