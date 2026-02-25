package ArrayProgramsBasic;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Just print unique values

		//int[] arr = { 2, 2, 3, 4, 4, 5,4,4,4 };
		
		int arr[] = { 1, 2, 3, 3, 4, 5, 5, 5, 7, 7 };

		for (int i = 0; i < arr.length; i++) {
			boolean isDuplicate = false;

			for (int j = 0; j < i; j++) {
				
				if (arr[i] == arr[j]) {
					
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
