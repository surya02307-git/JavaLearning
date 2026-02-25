package JavaBasicPrograms;

import java.util.Scanner;

public class _13FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.print("Enter the number of terms: ");
		int count = scan.nextInt(); // Number of terms in the Fibonacci sequence
		
		int num1 = 0;
		int num2 = 1; // First two terms of the Fibonacci sequence
		
		for (int i = 0; i < count; i++) {
			
			System.out.print(num1 + " "); // Print the current term

			int num3 = num1 + num2; // Calculate the next term
			num1 = num2; // Update 'first' to the next term
			num2 = num3; // Update 'second' to the next term
		}

	}

}
