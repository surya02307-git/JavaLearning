package Java_RahulShetty;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 11%2 = 1 - Remainder
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your number: ");
		int num = scan.nextInt();

		boolean isPrime = false;

		for (int i = 2; i < num / 2; i++) {

			if (num % 2 == 0) {
				isPrime = true;
				break;
			}
		}
		if (isPrime) {
			System.out.println("Not a Prime number");
		} else {
			System.out.println("Prime Number");
		}

	}

}
