package ArrayProgramsBasic;

public class UniqueElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 2, 3, 3, 5, 6, 6, 7 };

		for (int i = 0; i < arr.length; i++) {

			boolean isDuplicate = false;

			for (int j = 0; j < arr.length; j++) {

				if (i != j && arr[i] == arr[j]) {
					isDuplicate = true;
					break;
				}
			}

			if (!isDuplicate) {

				System.out.print(arr[i] + " ");
			}
		}

	}

}
