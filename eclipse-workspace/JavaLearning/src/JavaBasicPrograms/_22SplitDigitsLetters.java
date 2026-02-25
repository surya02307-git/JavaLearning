package JavaBasicPrograms;

import java.util.Scanner;

public class _22SplitDigitsLetters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your number: ");
		String input = scan.nextLine();
		
		String digits = "";
		String letters = "";
		
		for (int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);
			
			if (Character.isDigit(ch)) {
				digits = digits + ch;	
			} 
			else if (Character.isLetter(ch)) {
				letters = letters + ch;
			}
		}
		System.out.println(digits);
		System.out.println(letters);

	}

}
