package JavaBasicPrograms;

import java.util.Scanner;

public class _16ReversSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your sentence: ");
		// String input = scan.nextLine();
		String input = "Java is a Fun Language";

		String[] words = input.split(" ");

		String reversedString = "";

		for (int i = words.length - 1; i >= 0; i--) {
			reversedString = reversedString + words[i];

			if (i > 0) {
				reversedString = reversedString + " ";
			}
		}
		System.out.print(reversedString);

	}

}
