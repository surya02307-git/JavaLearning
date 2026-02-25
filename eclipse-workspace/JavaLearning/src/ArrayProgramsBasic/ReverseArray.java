package ArrayProgramsBasic;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1, 2, 3, 4, 5 };

		int start = 0;
		int end = arr.length - 1;

		while (start < end) {
			
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;

			start++;
			end--;
		}

		for (int revArray : arr) {
			
			System.out.print(revArray + " ");
		}
		
		System.out.println();
		
		//OR
		
		int[] arr1 = { 1, 2, 3, 4, 5 };

		for (int i = arr1.length - 1; i >= 0; i--) {
			
			
			System.out.print(arr1[i] + " ");
		}

	}

}
