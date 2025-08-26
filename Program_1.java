package coding_questions;
import java.util.Scanner;

//I have given the class name as Program_1 instead of mentioned guidelines as Program-1 as it is not a 
//valid class name in java

public class Program_1 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Choose one of the below operations:");
		System.out.println(" 1: ADDITION\n 2: SUBTRACTION\n 3: MULTIPLICATION\n 4: DIVISION\n");
		String type_of_operation = scan.next();
		switch(type_of_operation) {
		case "1":
			System.out.println("Enter 1st number");
			double a = scan.nextDouble();
			System.out.println("Enter 2nd number");
			double b = scan.nextDouble();
			double add_result = a + b;
			System.out.println("Result of " + a + " + " + b + " is: " + add_result);
			break;
		case "2":
			System.out.println("Enter 1st number");
			double c = scan.nextDouble();
			System.out.println("Enter 2nd number");
			double d = scan.nextDouble();
			double sub_result = c - d;
			System.out.println("Result of " + c + " - " + d + " is: " + sub_result);
			break;
		case "3":
			System.out.println("Enter 1st number");
			double e = scan.nextDouble();
			System.out.println("Enter 2nd number");
			double f = scan.nextDouble();
			double mul_result = e * f;
			System.out.println("Result of " + e + " * " + f + " is: " + mul_result);
			break;
		case "4":
			System.out.println("Enter 1st number");
			double g = scan.nextDouble();
			System.out.println("Enter 2nd number");
			double h = scan.nextDouble();
			double div_result = 0;
			if(h==0) {
			System.out.println("Cannot divide by zero");
			}else {
				div_result = g/h;
			System.out.println("Result of " + g + " / " + h + " is: " + div_result);
			}
			break;
			
		default:
			System.out.println("ENTER VALID OPTION");
		}
		
	}

}
