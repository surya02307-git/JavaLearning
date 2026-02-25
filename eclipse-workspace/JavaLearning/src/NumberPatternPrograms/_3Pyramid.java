package NumberPatternPrograms;

import java.util.Scanner;

public class _3Pyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your input: ");
		int num = scan.nextInt();

		for(int i=0;i<num;i++) {
			
			for(int j=0;j<num-i;j++) {
				
				System.out.print(" ");
			}
			
			for(int k=0;k<=i;k++) {
				System.out.print("* ");
			}
			System.out.println("");
				
		}
		
	}

}
