package JavaBasicPrograms;

public class _25MaxElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 10, 50, 20, 90, 30 };

		int max = arr[0]; // assume first element is max

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > max) {
				max = arr[i];
			}

		}
		System.out.println("Maximum element: " + max);

	}

}
