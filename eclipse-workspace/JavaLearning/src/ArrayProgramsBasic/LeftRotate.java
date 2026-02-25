package ArrayProgramsBasic;

public class LeftRotate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Left Rotate Array by 1
		// Input: {1, 2, 3, 4, 5} → Output: {2, 3, 4, 5, 1}

		int arr[] = { 1, 2, 3, 4, 5 };

		int first = arr[0];

		for (int i = 0; i < arr.length - 1; i++) {

			arr[i] = arr[i + 1];
		}

		arr[arr.length - 1] = first;

		for (int res : arr) {
			System.out.print(res + " ");
		}

	}

}
