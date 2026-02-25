package NumberPatternPrograms;

import java.util.Scanner;

public class _2LeftTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your input: ");
		int num = scan.nextInt();

		for (int i = 1; i <= num; i++) {

			for (int j = 1; j <= num - i; j++) {
				System.out.print(" ");
			}

			for (int k = 1; k <= i; k++) {
				System.out.print(k);

			}
			System.out.println();

		}
	}

}
