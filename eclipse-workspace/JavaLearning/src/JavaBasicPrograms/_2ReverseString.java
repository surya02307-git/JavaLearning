package JavaBasicPrograms;

import java.util.Scanner;

public class _2ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your input: ");
		String input = scan.nextLine();
		String result = "";
		for (int i = input.length() - 1; i >= 0; i--) {

			result = result + input.charAt(i);
		}
		System.out.print(result);

	}

}
