package JavaBasicPrograms;

public class _26SecondLargestNumberArray2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 1, 3, 11, 7, 8, 2, 9, 12 };

		int largest = Integer.MIN_VALUE;
		int SecLargest = Integer.MIN_VALUE;

		for (int num : arr) {

			if (num > largest) {
				SecLargest = largest; // update second largest
				largest = num; // update largest

			} 
			else if (num > SecLargest && num != largest) {
				SecLargest = num;
			}
		}
		System.out.println("Second Largest Element: " + SecLargest);

	}

}
