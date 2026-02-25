package ArrayProgramsBasic;

public class RemoveElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 10, 20, 30, 40 };

		int remove = 30;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != remove) {

				System.out.print(arr[i] + " ");
			}
		}
	}

}
