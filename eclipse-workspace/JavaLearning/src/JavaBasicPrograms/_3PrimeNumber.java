package JavaBasicPrograms;

import java.util.Scanner;

public class _3PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your number: ");
		int num = scan.nextInt();

		boolean isPrime = true;

		if (num <= 1) {
			isPrime = false;
		} else {

			for (int i = 2; i * i <= num; i++) {
				if (num % i == 0) {
					isPrime = false;
					break;
				}
			}
		}

		if (isPrime) {
			System.out.println("Prime Number");

		} else {
			System.out.println("Not a Prime Number");
		}

	}

}

/*
 *1 - Not a Prime Number
 *2 - Even Prime Number
 *3 - Prime Number 
 *4 - Not a Prime Number
 * 
 * ✅ This is an optimization: You don’t need to check all the way to num,
 * because if num has a divisor larger than its square root, the corresponding
 * smaller divisor would have been found already.
 * 
 * i++ → Increase i by 1 in each loop
 * 
 * So for example: If num = 25, loop runs for i = 2, 3, 4, 5, because 5*5 = 25
 * 
 */
