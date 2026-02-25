package JavaBasicPrograms;

import java.util.Scanner;

public class _20AmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 153, 370, 371, 9474

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your number: ");
		int num = scan.nextInt();
		int tempNum = num;
		int finalNum = num;

		// Find number Length
		int length = 0;
		if (num == 0) {
			length = 1;
		} else {
			while (num != 0) {
				num = num / 10;
				length++;
			}
		}
		System.out.println("The length is " + length);

		int result = 0;
		while (tempNum != 0) {
			int rem = tempNum % 10;
			int power = 1;
			for (int i = 0; i < length; i++) {
				power = power * rem;
			}
			result = result + power;
			tempNum = tempNum / 10;
		}
		if (result == finalNum) {
			System.out.println("Amstrong Number");
		} else {
			System.out.println("Not Amstrong Number");
		}

	}

}
