package NumberPatternPrograms;

import java.util.Scanner;

public class NumAdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your number: ");
		int stop = scan.nextInt();

		int num = 1;

		for (int i = 1; i <= stop; i++) {

			for (int j = 1; j <= i; j++) {

				if (num > stop) {

					break;
				}
				System.out.print(num+" ");
				num++;

			}
			System.out.println();
		}

	}

}
