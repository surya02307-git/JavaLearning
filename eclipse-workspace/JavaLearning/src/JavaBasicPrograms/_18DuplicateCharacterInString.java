package JavaBasicPrograms;

import java.util.Scanner;

public class _18DuplicateCharacterInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your input String :");
		// String input1 = scan.nextLine();

		String input = "programmmming";

		for (int i = 0; i < input.length(); i++) {
			Boolean isAlreadyPrinted = false;

			for (int j = 0; j < i; j++) {

				if (input.charAt(i) == input.charAt(j)) {
					isAlreadyPrinted = true;
					break;
				}
			}
			if (!isAlreadyPrinted) {
				int count = 0;

				for (int k = 0; k < input.length(); k++) {
					if (input.charAt(i) == input.charAt(k)) {
						count++;
					}
				}
				if (count > 1) {
					System.out.println(input.charAt(i));
				}
			}
		}

	}

}
