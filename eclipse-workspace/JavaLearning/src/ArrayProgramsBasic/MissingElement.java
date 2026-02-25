package ArrayProgramsBasic;

public class MissingElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1, 3, 4 };

		int n = 4; // total element

		int total = n * (n + 1) / 2;

		int sum = 0;

		for (int i = 0; i < arr.length; i++) {

			sum = sum + arr[i];
		}

		System.out.println(total - sum);

	}

}
