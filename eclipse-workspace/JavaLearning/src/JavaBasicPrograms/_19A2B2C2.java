package JavaBasicPrograms;

import java.util.Scanner;

public class _19A2B2C2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your input: ");
		String input = scan.nextLine();
		String output = "";

		for (int i = 0; i < input.length(); i = i + 2) {

			char ch = input.charAt(i);
			char nextChar = input.charAt(i + 1);
			int count = nextChar - '0';

			for (int j = 0; j < count; j++) {
				output = output + ch;
			}
		}

		System.out.print(output);
	}
}
