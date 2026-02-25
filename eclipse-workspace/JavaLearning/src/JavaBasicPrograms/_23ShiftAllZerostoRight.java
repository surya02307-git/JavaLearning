
package JavaBasicPrograms;

public class _23ShiftAllZerostoRight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 0, 12, 0, 5, 0, 0, 13, 12 };
		int index = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != 0) {
				arr[index] = arr[i];
				index++;
			}
		}
		while (index < arr.length) {
			arr[index] = 0;
			index++;
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
