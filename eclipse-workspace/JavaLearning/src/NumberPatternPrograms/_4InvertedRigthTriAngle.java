package NumberPatternPrograms;

import java.util.Scanner;

public class _4InvertedRigthTriAngle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your input: ");
		int num = scan.nextInt();

		for(int i=num;i>=1;i--) {
			
			for(int j=0;j<i;j++) {
				System.out.print("*");
			}
			System.out.println("");
		}
		
	}

}
