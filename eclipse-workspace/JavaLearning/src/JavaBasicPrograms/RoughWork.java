package JavaBasicPrograms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RoughWork {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your input: ");
		int num = scan.nextInt();
//		String input = scan.nextLine();
		
		for(int i=0;i<num;i++) {
			
			for(int j=0;j<=i;j++) {
				
				System.out.print("*");
				System.out.print(" ");
			}
			System.out.println();
		}

		

	}
}
