package JavaBasicPrograms;

import java.util.Scanner;

public class _21NumberPalindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your number: ");
		int num = scan.nextInt();
		
		int rem, temp, sum = 0;
		
		temp = num;
		
		while (temp > 0) {
			rem = temp % 10;
			sum = sum * 10 + rem;
			temp = temp / 10;
		}
		// System.out.println(sum); - Reverse a number
		if (sum == num) {
			System.out.println("Palindrom");
		} else {
			System.out.println("Not Palindrom");
		}

	}

}
