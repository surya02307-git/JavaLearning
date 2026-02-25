package JavaBasicPrograms;

import java.util.Scanner;

public class _7ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your number: ");
		int num = scan.nextInt();
		int rem, sum = 0;

		while (num > 0) {

			rem = num % 10;
			sum = sum * 10 + rem;
			num = num / 10;

		}
		System.out.println(sum);

	}

}
