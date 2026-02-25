package NumberPatternPrograms;

import java.util.Scanner;

public class _1RightTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your input: ");
		int num = scan.nextInt();

		for (int i = 1; i <= num; i++) {

			for (int j = 1; j <= i; j++) {

				System.out.print(j+" ");
				
			}
			System.out.println();
		}

	}

}
