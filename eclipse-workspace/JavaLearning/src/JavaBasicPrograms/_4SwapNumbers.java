package JavaBasicPrograms;

import java.util.Scanner;

public class _4SwapNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Before Swap");
		int a = scan.nextInt();
		int b = scan.nextInt();

		System.out.println("After Swap");

//		int temp = a;
//		a = b;
//		b = temp;
//
//		System.out.println(a);
//		System.out.println(b);

		a = a + b;
		b = a - b;
		a = a - b;

		System.out.println(a);
		System.out.println(b);

	}

}
