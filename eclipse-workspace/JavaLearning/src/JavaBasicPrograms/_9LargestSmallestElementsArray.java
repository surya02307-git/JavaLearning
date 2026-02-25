package JavaBasicPrograms;

public class _9LargestSmallestElementsArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 11, 12, 2, 4, 7, 9, 1 };
		int small = arr[0];
		int large = arr[0];

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < small) {
				small = arr[i];
			}

			else if (arr[i] > large) {
				large = arr[i];
			}

		}
		System.out.println(small);
		System.out.println(large);

	}

}
