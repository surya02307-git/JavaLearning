package ArrayProgramsBasic;

public class RightRotate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Right Rotate Array by 1

		// Input: {1, 2, 3, 4, 5} → Output: {5, 1, 2, 3, 4}

		int arr[] = { 1, 2, 3, 4, 5 };

		int last = arr[arr.length - 1];

		for (int i = arr.length - 1; i > 0; i--) {

			arr[i] = arr[i - 1];

		}

		arr[0] = last;

		for (int res : arr) {
			System.out.print(res+" ");
		}

	}

}
